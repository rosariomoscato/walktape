package com.walktape.app.ui.screens.library

import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Test

class SongRowGesturesTest {
    private val play: () -> Unit = {}
    private val select: () -> Unit = {}

    @Test fun `a row that can play taps to play and has no long press`() {
        val gestures = songRowGestures(onClick = play, onSelect = null)

        assertSame(play, gestures.tap)
        assertNull(gestures.longPress)
    }

    @Test fun `a row that only selects keeps tap and long press on selection`() {
        val gestures = songRowGestures(onClick = null, onSelect = select)

        assertSame(select, gestures.tap)
        assertSame(select, gestures.longPress)
    }

    @Test fun `a row that can do both taps to play and long presses to select`() {
        val gestures = songRowGestures(onClick = play, onSelect = select)

        assertSame(play, gestures.tap)
        assertSame(select, gestures.longPress)
    }

    @Test fun `a row without callbacks has no action`() {
        val gestures = songRowGestures(onClick = null, onSelect = null)

        assertNull(gestures.tap)
        assertNull(gestures.longPress)
    }
}
