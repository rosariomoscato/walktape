package com.walktape.app.core.library

import com.walktape.app.core.db.AlbumEntity
import com.walktape.app.core.db.ArtistEntity
import com.walktape.app.core.db.SongEntity
import com.walktape.app.ui.components.MetadataKind
import com.walktape.app.ui.components.MetadataLink
import com.walktape.app.ui.components.artistIdForCredit
import com.walktape.app.ui.components.isAvailable
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class MetadataLinksTest {
    @Test fun onlyTheTrackArtistCreditMatchesTheTrackArtistId() {
        val song = SongEntity(
            1, "song", null, "compilation", "track-artist", "Track", "Compilation",
            "Guest", "Various artists", "Guest feat. Another", 1, 1, null, null, null,
            60, 0, null, null, 0, null, null, null, null,
        )
        assertEquals("track-artist", song.artistIdForCredit(song.artist))
        assertNull(song.artistIdForCredit(song.albumArtist))
        assertNull(song.artistIdForCredit(song.displayArtist))
        assertNull(song.copy(artistId = null).artistIdForCredit(song.artist))
    }

    @Test fun resolvesExactIdsAndRejectsRemovedTargetsAndProfileSwitches(): Unit = runBlocking {
        val dao = FakeLibraryDao()
        val artist = ArtistEntity(1, "artist/right", "Same name", null, 1)
        val album = AlbumEntity(1, "album/right", "Same title", artist.name, artist.id,
            null, 1, 60, null, null, null, true, null)
        dao.upsertArtists(listOf(artist, artist.copy(id = "artist/wrong"), artist.copy(profileId = 2)))
        dao.upsertAlbums(listOf(album, album.copy(id = "album/wrong"), album.copy(profileId = 2)))
        val artistLink = MetadataLink(1, MetadataKind.ARTIST, artist.id, artist.name)
        val albumLink = MetadataLink(1, MetadataKind.ALBUM, album.id, album.name)

        assertTrue(artistLink.isAvailable(dao) { 1L })
        assertTrue(albumLink.isAvailable(dao) { 1L })
        assertFalse(artistLink.isAvailable(dao) { 2L })
        val profileReads = listOf(1L, 2L).iterator()
        assertFalse(albumLink.isAvailable(dao) { profileReads.next() })

        dao.artists.remove(1L to artist.id)
        dao.albums.remove(1L to album.id)
        assertFalse(artistLink.isAvailable(dao) { 1L })
        assertFalse(albumLink.isAvailable(dao) { 1L })
    }
}
