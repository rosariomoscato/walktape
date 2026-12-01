package com.walktape.app.core.library

import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.walktape.app.core.db.AlbumEntity
import com.walktape.app.core.db.SongEntity
import com.walktape.app.core.db.WalkTapeDatabase
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ArtistAlbumSongsTest {
    @Test fun artistQueueFollowsAlbumOrderAndUsesOnlyTheProfilesArtistAlbums() = runBlocking {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val db = Room.inMemoryDatabaseBuilder(context, WalkTapeDatabase::class.java).build()
        try {
            val dao = db.libraryDao()
            val album = AlbumEntity(1, "zeta", "Zeta", "Artist", "artist", null, 3,
                300, 2000, null, null, false, null)
            val first = SongEntity(profileId = 1, id = "first", parent = null, albumId = album.id,
                artistId = "guest", title = "First", album = album.name, artist = "Guest",
                albumArtist = album.artist, displayArtist = "Guest", track = 1, discNumber = 1,
                year = 2000, genre = null, coverArt = null, duration = 100, bitRate = 320,
                suffix = "mp3", contentType = "audio/mpeg", size = 1000, path = null,
                created = null, starred = null, type = "music")

            dao.upsertAlbums(listOf(
                album.copy(id = "unknown", name = "Aardvark", year = null),
                album.copy(id = "new", name = "Aardvark", year = 2005),
                album.copy(id = "zeta-copy"),
                album,
                album.copy(id = "alpha", name = "alpha"),
                album.copy(id = "early", name = "Zulu", year = 1990),
                album.copy(id = "other", artistId = "other"),
                album.copy(id = "empty", artistId = "empty"),
                album.copy(profileId = 2),
                album.copy(profileId = 2, id = "foreign-only"),
            ))
            dao.upsertSongs(listOf(
                first.copy(id = "unknown", albumId = "unknown"),
                first.copy(id = "new", albumId = "new"),
                first.copy(id = "copy-disc-two", albumId = "zeta-copy", discNumber = 2),
                first.copy(id = "copy-track-two", albumId = "zeta-copy", track = 2),
                first.copy(id = "copy-first", albumId = "zeta-copy"),
                first.copy(id = "disc-two", discNumber = 2),
                first.copy(id = "track-two", track = 2),
                first.copy(id = "first-tie"),
                first,
                first.copy(id = "alpha", albumId = "alpha"),
                first.copy(id = "early", albumId = "early"),
                first.copy(id = "participation", albumId = "other", artistId = "artist"),
                first.copy(profileId = 2, id = "other-profile"),
                first.copy(id = "without-local-album", albumId = "foreign-only"),
            ))

            assertEquals(
                listOf(
                    "early", "alpha",
                    "first", "first-tie", "track-two", "disc-two",
                    "copy-first", "copy-track-two", "copy-disc-two",
                    "new", "unknown",
                ),
                dao.artistAlbumSongs(1, "artist").map { it.id },
            )
            assertEquals(listOf("other-profile"), dao.artistAlbumSongs(2, "artist").map { it.id })
            assertTrue(dao.observeArtistHasSongs(1, "artist").first())
            assertFalse(dao.observeArtistHasSongs(1, "empty").first())
            assertTrue(dao.artistAlbumSongs(1, "empty").isEmpty())
        } finally {
            db.close()
        }
    }
}
