package com.walktape.app.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.walktape.app.Graph
import com.walktape.app.R
import com.walktape.app.core.db.SongEntity
import java.text.DateFormat
import java.util.Date

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListeningHistorySheet(profileId: Long, onDismiss: () -> Unit) {
    val flow = remember(profileId) { Graph.database.scrobbleDao().history(profileId) }
    val history by flow.collectAsStateWithLifecycle(emptyList())
    val songIds = remember(history) { history.map { it.songId }.toSet() }
    val songs by key(profileId, songIds) {
        produceState<Map<String, SongEntity>>(emptyMap()) {
            if (songIds.isNotEmpty()) {
                value = Graph.database.libraryDao().songsByIds(profileId, songIds.toList()).associateBy { it.id }
            }
        }
    }
    val rows = remember(history, songs) { historyRows(history, songs) }
    ModalBottomSheet(onDismissRequest = onDismiss) {
        LazyColumn(Modifier.fillMaxWidth().heightIn(max = 600.dp).navigationBarsPadding(),
            contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                Text(stringResource(R.string.listening_history), style = MaterialTheme.typography.titleLarge)
                TextButton(onClick = { Graph.scrobbleSender.trigger() }) { Text(stringResource(R.string.listening_retry)) }
                if (history.isEmpty()) Text(stringResource(R.string.home_section_empty))
            }
            items(rows, key = { it.event.eventId }) { row ->
                ListeningHistoryRow(row)
            }
        }
    }
}

@Composable
private fun ListeningHistoryRow(row: HistoryRow) {
    val event = row.event
    val onPlay: (() -> Unit)? = row.playableSong?.let { song ->
        { Graph.playback.playNow(listOf(song)) }
    }
    val rowAction = if (onPlay == null) Modifier.semantics(mergeDescendants = true) {} else Modifier.clickable(onClick = onPlay)
    Row(
        Modifier.fillMaxWidth().heightIn(min = 48.dp).then(rowAction),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text(event.title, style = MaterialTheme.typography.titleMedium)
            event.artist?.let { Text(it) }
            Text(DateFormat.getDateTimeInstance().format(Date(event.playedAtMs)), style = MaterialTheme.typography.bodySmall)
            Text(stringResource(if (event.sentAt == null) R.string.listening_pending else R.string.listening_sent),
                style = MaterialTheme.typography.bodySmall)
        }
        if (onPlay != null) {
            IconButton(onClick = onPlay, modifier = Modifier.size(48.dp)) {
                Icon(Icons.Filled.PlayArrow, contentDescription = stringResource(R.string.selection_play_now))
            }
        }
    }
}
