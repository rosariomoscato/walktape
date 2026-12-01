package com.walktape.app.ui.screens.library

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.itemKey
import androidx.paging.LoadState
import com.walktape.app.R
import com.walktape.app.core.db.BrowseResult
import com.walktape.app.ui.components.SongMetadataActions
import com.walktape.app.ui.components.indexedMetadataSong
import com.walktape.app.core.db.PlaylistEntity
import com.walktape.app.core.library.BrowseKind
import com.walktape.app.core.library.LibraryFilter
import com.walktape.app.core.library.searchKinds
import com.walktape.app.ui.components.SectionHeader

@Composable
fun LibraryFilters(model: LibraryViewModel, filter: LibraryFilter) {
    val genres by model.genres.collectAsStateWithLifecycle()
    val years by model.years.collectAsStateWithLifecycle()
    var genreMenu by remember { mutableStateOf(false) }
    var yearMenu by remember { mutableStateOf(false) }
    FlowRow(Modifier.padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Box {
            TextButton(onClick = { genreMenu = true }) { Text(filter.genre ?: stringResource(R.string.filter_genre)) }
            DropdownMenu(genreMenu, { genreMenu = false }, modifier = Modifier.heightIn(max = 300.dp)) {
                DropdownMenuItem(text = { Text(stringResource(R.string.filter_all)) }, onClick = {
                    model.setFilter(null, filter.year, filter.offlineOnly); genreMenu = false
                })
                genres.forEach { genre -> DropdownMenuItem(text = { Text(genre) }, onClick = {
                    model.setFilter(genre, filter.year, filter.offlineOnly); genreMenu = false
                }) }
            }
        }
        Box {
            TextButton(onClick = { yearMenu = true }) { Text(filter.year?.toString() ?: stringResource(R.string.filter_year)) }
            DropdownMenu(yearMenu, { yearMenu = false }, modifier = Modifier.heightIn(max = 300.dp)) {
                DropdownMenuItem(text = { Text(stringResource(R.string.filter_all)) }, onClick = {
                    model.setFilter(filter.genre, null, filter.offlineOnly); yearMenu = false
                })
                years.forEach { year -> DropdownMenuItem(text = { Text(year.toString()) }, onClick = {
                    model.setFilter(filter.genre, year, filter.offlineOnly); yearMenu = false
                }) }
            }
        }
        FilterChip(selected = filter.offlineOnly, onClick = {
            model.setFilter(filter.genre, filter.year, !filter.offlineOnly)
        }, label = { Text(stringResource(R.string.filter_offline)) })
    }
}

@Composable
fun PlaylistItems(items: LazyPagingItems<Any>, profileId: Long, model: LibraryViewModel, onOpen: (String) -> Unit) {
    val busy by model.playlistBusy.collectAsStateWithLifecycle()
    val selected by model.selection.collectAsStateWithLifecycle()
    var newDialogOpen by remember { mutableStateOf(false) }
    LazyColumn(Modifier.fillMaxSize()) {
        item {
            TextButton(onClick = { newDialogOpen = true }, enabled = !busy,
                modifier = Modifier.padding(start = 8.dp)) {
                Text(stringResource(R.string.playlist_new))
            }
        }
        items(count = items.itemCount, key = items.itemKey(::libraryItemKey)) { index ->
            (items[index] as? PlaylistEntity)?.takeIf { it.profileId == profileId }?.let { playlist ->
                val selectionLabel = stringResource(R.string.download_select_playlist, playlist.name)
                Row(Modifier.fillMaxWidth()) {
                    Checkbox(checked = playlist.id in selected,
                        onCheckedChange = { model.toggleSelection(playlist.id) },
                        modifier = Modifier.semantics { contentDescription = selectionLabel })
                    Box(Modifier.weight(1f)) { PlaylistRow(playlist) { onOpen(playlist.id) } }
                }
            }
        }
    }
    if (newDialogOpen) {
        NewPlaylistDialog(busy, onDismiss = { newDialogOpen = false }, onCreate = { name ->
            newDialogOpen = false
            model.createPlaylist(name)
        })
    }
}

@Composable
fun PlaylistRow(playlist: PlaylistEntity, onOpen: () -> Unit) {
    TextButton(onClick = onOpen, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 4.dp)) {
            Text(playlist.name, style = MaterialTheme.typography.titleMedium)
            Text(stringResource(R.string.library_album_songs, playlist.songCount) + " • " + durationLabel(playlist.duration), style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
internal fun SearchItems(
    results: LazyPagingItems<BrowseResult>,
    input: LibraryBrowseInput,
    onKind: (BrowseKind?) -> Unit,
    onResult: (BrowseResult) -> Unit,
) {
    val searching = input.filter.query.isNotBlank()
    val grouped = searching && input.kind == null
    LazyColumn(Modifier.fillMaxSize()) {
        if (searching) {
            item(key = "search-kinds") {
                FlowRow(Modifier.padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    (listOf(null) + searchKinds).forEach { kind ->
                        FilterChip(
                            selected = kind == input.kind,
                            onClick = { onKind(kind) },
                            modifier = Modifier.heightIn(min = 48.dp).testTag("library-search-kind-${kind?.name ?: "ALL"}"),
                            label = { Text(stringResource(kind.searchLabel())) },
                        )
                    }
                }
            }
        }
        if (grouped) {
            val groups = results.itemSnapshotList.items.filter { it.profileId == input.profileId }.groupBy { it.kind }
            searchKinds.forEach { kind ->
                val rows = groups[kind.name].orEmpty()
                if (rows.isNotEmpty()) {
                    item(key = "search-heading-${kind.name}") {
                        SectionHeader(stringResource(kind.searchLabel()),
                            Modifier.testTag("library-search-heading-${kind.name}").semantics { heading() })
                    }
                    items(rows, key = ::libraryItemKey) { result -> SearchRow(result) { onResult(result) } }
                }
            }
        } else {
            items(count = results.itemCount, key = results.itemKey(::libraryItemKey)) { index ->
                results[index]?.takeIf { it.profileId == input.profileId }?.let { result ->
                    SearchRow(result) { onResult(result) }
                }
            }
        }
        val refresh = results.loadState.refresh
        val append = results.loadState.append
        when {
            refresh is LoadState.Error || append is LoadState.Error -> item {
                TextButton(onClick = results::retry) { Text(stringResource(R.string.action_retry)) }
            }
            searching && (refresh is LoadState.Loading || append is LoadState.Loading) -> item {
                LinearProgressIndicator(Modifier.fillMaxWidth())
            }
            results.itemCount == 0 && refresh is LoadState.NotLoading -> item {
                Text(stringResource(R.string.library_no_results), Modifier.padding(16.dp))
            }
        }
    }
}

private fun BrowseKind?.searchLabel(): Int = when (this) {
    null -> R.string.library_tab_all
    BrowseKind.ARTIST -> R.string.library_tab_artists
    BrowseKind.ALBUM -> R.string.library_tab_albums
    BrowseKind.SONG -> R.string.library_tab_songs
    BrowseKind.GENRE -> R.string.library_tab_genres
    BrowseKind.PLAYLIST -> R.string.library_tab_playlists
}

@Composable
private fun SearchRow(result: BrowseResult, onClick: () -> Unit) {
    val kind = BrowseKind.valueOf(result.kind)
    val modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)
    TextButton(onClick = onClick, modifier = if (kind == BrowseKind.SONG) {
        modifier.testTag("library-search-song-${result.id}")
    } else modifier) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f).padding(horizontal = 16.dp, vertical = 8.dp)) {
                Text(result.title, style = MaterialTheme.typography.titleMedium)
                Text(listOfNotNull(stringResource(kind.searchLabel()), result.subtitle).joinToString(" • "),
                    style = MaterialTheme.typography.bodySmall)
            }
            if (kind == BrowseKind.SONG) Icon(Icons.Filled.PlayArrow, contentDescription = null)
        }
    }
    if (kind == BrowseKind.SONG && !result.subtitle.isNullOrBlank()) {
        indexedMetadataSong(result.profileId, result.id)?.let { song ->
            SongMetadataActions(song, result.subtitle, null, Modifier.padding(horizontal = 16.dp))
        }
    }
}
