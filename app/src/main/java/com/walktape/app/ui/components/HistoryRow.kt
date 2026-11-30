package com.walktape.app.ui.components

import com.walktape.app.core.db.ScrobbleEventEntity
import com.walktape.app.core.db.SongEntity

internal data class HistoryRow(val event: ScrobbleEventEntity, val playableSong: SongEntity?)

internal fun historyRows(events: List<ScrobbleEventEntity>, songs: Map<String, SongEntity>): List<HistoryRow> =
    events.map { event -> HistoryRow(event, songs[event.songId]) }
