package com.walktape.app.core.library

import android.icu.lang.UCharacter
import android.os.CancellationSignal
import androidx.paging.PagingSource
import androidx.paging.PagingState
import androidx.room.RoomDatabase
import com.walktape.app.core.db.BrowseResult
import java.text.Normalizer
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext

internal const val SEARCH_PREVIEW_LIMIT = 10
internal val searchKinds = listOf(BrowseKind.ARTIST, BrowseKind.ALBUM, BrowseKind.SONG, BrowseKind.GENRE, BrowseKind.PLAYLIST)
private val whitespace = Regex("[\\s\\p{Z}]+")
private val marks = Regex("\\p{M}+")

private fun fold(text: String): String =
    marks.replace(Normalizer.normalize(UCharacter.foldCase(text, true), Normalizer.Form.NFD), "")

/**
 * SQLite applies the indexed profile constraint and existing filters. Its cursor lets us fold
 * candidates in bounded memory, stopping as soon as the requested number of matches is collected.
 */
internal class LibrarySearch(
    private val database: RoomDatabase,
    private val profileId: Long,
    private val filter: LibraryFilter,
) {
    private val tokens by lazy { filter.query.split(whitespace).map(::fold).filter(String::isNotEmpty).distinct() }

    fun source(kind: BrowseKind?): PagingSource<Int, BrowseResult> = object : PagingSource<Int, BrowseResult>() {
        override fun getRefreshKey(state: PagingState<Int, BrowseResult>): Int? = null

        override suspend fun load(params: LoadParams<Int>): LoadResult<Int, BrowseResult> = try {
            val offset = params.key ?: 0
            if (kind == null) {
                val previews = searchKinds.flatMap { read(it, 0, SEARCH_PREVIEW_LIMIT).rows }
                LoadResult.Page(previews, prevKey = null, nextKey = null)
            } else {
                val page = read(kind, offset, params.loadSize)
                LoadResult.Page(page.rows, prevKey = null, nextKey = page.nextOffset)
            }
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (error: Exception) {
            LoadResult.Error(error)
        }
    }

    private data class Matches(val rows: List<BrowseResult>, val nextOffset: Int? = null)

    private suspend fun read(kind: BrowseKind, offset: Int, limit: Int): Matches = withContext(Dispatchers.IO) {
        if (tokens.isEmpty()) return@withContext Matches(emptyList())
        val query = BrowseQueries.searchCandidates(kind, profileId, filter, offset)
        suspendCancellableCoroutine { continuation ->
            val signal = CancellationSignal()
            continuation.invokeOnCancellation { signal.cancel() }
            continuation.resumeWith(runCatching {
                val rows = ArrayList<BrowseResult>(limit)
                var nextOffset = offset
                database.query(query, signal).use { cursor ->
                    while (rows.size < limit) {
                        continuation.context.ensureActive()
                        if (!cursor.moveToNext()) break
                        nextOffset++
                        val fields = (1 until cursor.columnCount).mapNotNull { column ->
                            cursor.getString(column)?.let(::fold)
                        }
                        if (tokens.all { token -> fields.any { token in it } }) {
                            rows += BrowseResult(kind.name, profileId, cursor.getString(0), cursor.getString(1),
                                if (kind.subtitle != null) cursor.getString(2) else null)
                        }
                    }
                    Matches(rows, nextOffset.takeIf { rows.size == limit })
                }
            })
        }
    }
}
