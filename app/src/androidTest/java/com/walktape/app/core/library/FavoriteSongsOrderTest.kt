package com.walktape.app.core.library

import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.walktape.app.core.db.SongEntity
import com.walktape.app.core.db.WalkTapeDatabase
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class FavoriteSongsOrderTest {
    @Test fun allFavoritesExceedPreviewLimitAndStayInProfileOrder(): Unit = runBlocking {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val db = Room.inMemoryDatabaseBuilder(context, WalkTapeDatabase::class.java).build()
        try {
            val older = (1..8).map { day ->
                song("song-0$day", starred = "2026-11-0${day}T08:00:00Z")
            }
            val newest = listOf(
                song("song-09", starred = "2026-11-10T08:00:00Z"),
                song("song-10", starred = "2026-11-10T08:00:00Z"),
            )
            val otherProfile = newest.first().copy(profileId = 2, starred = "2026-11-11T08:00:00Z")
            val foreignOnly = otherProfile.copy(id = "foreign")
            db.libraryDao().upsertSongs(
                older + newest.reversed() + listOf(
                    song("null-star", starred = null),
                    song("empty-star", starred = ""),
                    otherProfile,
                    foreignOnly,
                )
            )

            val browse = db.browseDao()
            val expected = newest + older.reversed()
            assertEquals(expected, browse.allFavoriteSongs(1))
            assertEquals(expected.take(8), browse.favoriteSongs(1).first())
            assertEquals(listOf(foreignOnly, otherProfile), browse.allFavoriteSongs(2))
            assertTrue(browse.allFavoriteSongs(3).isEmpty())
        } finally {
            db.close()
        }
    }

    private fun song(id: String, starred: String?) = SongEntity(
        profileId = 1, id = id, parent = null, albumId = null, artistId = null,
        title = id, album = null, artist = null, albumArtist = null, displayArtist = null,
        track = 0, discNumber = 0, year = null, genre = null, coverArt = null, duration = 100,
        bitRate = 320, suffix = "mp3", contentType = "audio/mpeg", size = 1000, path = null,
        created = null, starred = starred, type = "music",
    )
}
