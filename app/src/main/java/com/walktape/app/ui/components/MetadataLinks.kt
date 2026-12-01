package com.walktape.app.ui.components

import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.heightIn
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.walktape.app.Graph
import com.walktape.app.R
import com.walktape.app.core.db.LibraryDao
import com.walktape.app.core.db.SongEntity

internal enum class MetadataKind(val actionLabel: Int) {
    ARTIST(R.string.metadata_open_artist),
    ALBUM(R.string.metadata_open_album),
}

internal data class MetadataLink(val profileId: Long, val kind: MetadataKind, val id: String, val label: String)

/** Recheck the index and active profile at tap time, before leaving the source screen. */
internal suspend fun MetadataLink.isAvailable(dao: LibraryDao, activeProfileId: suspend () -> Long?): Boolean {
    if (activeProfileId() != profileId) return false
    val indexed = when (kind) {
        MetadataKind.ARTIST -> dao.artist(profileId, id) != null
        MetadataKind.ALBUM -> dao.album(profileId, id) != null
    }
    return indexed && activeProfileId() == profileId
}

internal val LocalOpenMetadata = staticCompositionLocalOf<((MetadataLink) -> Unit)?> { null }
private val LocalMetadataProfile = staticCompositionLocalOf<Long?> { null }

@Composable
internal fun MetadataNavigation(onOpen: (MetadataLink) -> Unit, content: @Composable () -> Unit) {
    val profiles by Graph.profiles.profiles.collectAsStateWithLifecycle(emptyList())
    CompositionLocalProvider(
        LocalOpenMetadata provides onOpen,
        LocalMetadataProfile provides profiles.firstOrNull { it.isActive }?.id,
        content = content,
    )
}

@Composable
internal fun indexedMetadataSong(profileId: Long, songId: String): SongEntity? {
    if (profileId != LocalMetadataProfile.current || songId.isBlank()) return null
    return key(profileId, songId) {
        val flow = remember { Graph.database.libraryDao().observeSong(profileId, songId) }
        val song by flow.collectAsStateWithLifecycle(null)
        song
    }
}

/** displayArtist can be a composite credit, whereas artistId identifies one artist. */
internal fun SongEntity.artistIdForCredit(credit: String?): String? =
    artistId.takeIf { !credit.isNullOrBlank() && credit == artist }

@Composable
internal fun indexedMetadataLink(profileId: Long, kind: MetadataKind, id: String?, label: String?): MetadataLink? {
    if (profileId != LocalMetadataProfile.current || id.isNullOrBlank() || label.isNullOrBlank()) return null
    return key(profileId, kind, id) {
        val dao = Graph.database.libraryDao()
        val indexed = when (kind) {
            MetadataKind.ARTIST -> {
                val artist by remember { dao.observeArtist(profileId, id) }.collectAsStateWithLifecycle(null)
                artist != null
            }
            MetadataKind.ALBUM -> {
                val album by remember { dao.observeAlbum(profileId, id) }.collectAsStateWithLifecycle(null)
                album != null
            }
        }
        if (indexed) MetadataLink(profileId, kind, id, label) else null
    }
}

@Composable
internal fun MetadataLinkButton(link: MetadataLink, modifier: Modifier = Modifier) {
    val open = LocalOpenMetadata.current ?: return
    TextButton(onClick = { open(link) }, modifier = modifier.heightIn(min = 48.dp)) {
        Text(stringResource(link.kind.actionLabel, link.label))
    }
}

/** Place beside the row's click target, never inside its play/select or favorite controls. */
@Composable
internal fun SongMetadataActions(song: SongEntity, artistCredit: String?, albumTitle: String?, modifier: Modifier) {
    val artist = indexedMetadataLink(song.profileId, MetadataKind.ARTIST, song.artistIdForCredit(artistCredit), artistCredit)
    val album = indexedMetadataLink(song.profileId, MetadataKind.ALBUM, song.albumId.takeIf { albumTitle == song.album }, albumTitle)
    if (artist != null || album != null) {
        FlowRow(modifier) {
            artist?.let { MetadataLinkButton(it) }
            album?.let { MetadataLinkButton(it) }
        }
    }
}
