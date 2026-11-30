package com.walktape.app.ui.screens.library

import kotlin.random.Random
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

class ArtistPlaybackOrderTest {
    private val songs = listOf("first", "second", "third", "fourth", "fifth")

    @Test fun shuffledOrderContainsEachSongExactlyOnce() {
        val shuffled = artistPlaybackOrder(songs, randomOrder = true, random = Random(42))

        assertEquals(songs.sorted(), shuffled.sorted())
        assertNotEquals(songs, shuffled)
    }

    @Test fun regularOrderIsPreserved() {
        assertEquals(songs, artistPlaybackOrder(songs, randomOrder = false))
    }
}
