package com.walktape.app.ui.screens.library

import kotlin.random.Random
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

class PlaybackOrderTest {
    private val songs = listOf("first", "second", "third", "fourth", "fifth")

    @Test fun shuffledOrderContainsEachSongExactlyOnce() {
        val shuffled = playbackOrder(songs, randomOrder = true, random = Random(42))

        assertEquals(songs.sorted(), shuffled.sorted())
        assertNotEquals(songs, shuffled)
    }

    @Test fun regularOrderIsPreserved() {
        assertEquals(songs, playbackOrder(songs, randomOrder = false))
    }

    @Test fun emptyInputStaysEmptyInBothModes() {
        val empty = emptyList<String>()
        assertEquals(empty, playbackOrder(empty, randomOrder = false))
        assertEquals(empty, playbackOrder(empty, randomOrder = true, random = Random(42)))
    }
}
