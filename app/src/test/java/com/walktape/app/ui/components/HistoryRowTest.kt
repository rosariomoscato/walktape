package com.walktape.app.ui.components

import com.walktape.app.core.db.ScrobbleEventEntity
import com.walktape.app.core.db.SongEntity
import org.junit.Assert.assertEquals
import org.junit.Test

class HistoryRowTest {
    @Test fun `maps songs by id in event order and keeps unavailable and repeated listens`() {
        val firstSong = song("first")
        val secondSong = song("second")
        val first = event("first", secondSong.id, 300L)
        val removed = event("removed", "missing", 200L)
        val third = event("third", firstSong.id, 400L)
        val repeated = event("repeated", secondSong.id, 100L).copy(sentAt = 150L)

        val rows = historyRows(
            listOf(first, removed, third, repeated),
            mapOf(firstSong.id to firstSong, secondSong.id to secondSong)
        )

        assertEquals(
            listOf(
                HistoryRow(first, secondSong),
                HistoryRow(removed, null),
                HistoryRow(third, firstSong),
                HistoryRow(repeated, secondSong)
            ),
            rows
        )
    }

    @Test fun `empty history produces no rows`() {
        val song = song("available")
        assertEquals(emptyList<HistoryRow>(), historyRows(emptyList(), mapOf(song.id to song)))
    }

    private fun event(id: String, songId: String, playedAt: Long) = ScrobbleEventEntity(
        profileId = 1, eventId = id, songId = songId, title = "Recorded $songId", artist = "Artist",
        album = null, playedAtMs = playedAt, listenedMs = 100L, createdAt = playedAt + 100L
    )

    private fun song(id: String) = SongEntity(
        profileId = 1, id = id, parent = null, albumId = null, artistId = null, title = "Library $id",
        album = null, artist = "Artist", albumArtist = null, displayArtist = null, track = 1,
        discNumber = 1, year = null, genre = null, coverArt = null, duration = 60, bitRate = 128,
        suffix = null, contentType = null, size = 0, path = null, created = null, starred = null, type = null
    )
}
