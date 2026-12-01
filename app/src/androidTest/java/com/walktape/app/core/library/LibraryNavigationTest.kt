package com.walktape.app.core.library

import android.content.Intent
import android.graphics.Rect
import android.os.Bundle
import android.os.SystemClock
import android.view.KeyEvent
import android.view.accessibility.AccessibilityNodeInfo
import androidx.paging.PagingSource
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.walktape.app.Graph
import com.walktape.app.MainActivity
import com.walktape.app.R
import com.walktape.app.core.db.AlbumEntity
import com.walktape.app.core.db.ArtistEntity
import com.walktape.app.core.db.PlaylistEntity
import com.walktape.app.core.db.PlaylistEntryEntity
import com.walktape.app.core.db.SongEntity
import com.walktape.app.core.net.ApiResult
import com.walktape.app.playback.PlaybackSnapshot
import com.walktape.app.playback.TestAudioEngine
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import kotlinx.coroutines.withTimeoutOrNull
import mockwebserver3.Dispatcher
import mockwebserver3.MockResponse
import mockwebserver3.MockWebServer
import mockwebserver3.RecordedRequest
import okio.Buffer
import org.junit.Assert.assertNull
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File

@RunWith(AndroidJUnit4::class)
class LibraryNavigationTest {
    private val instrumentation = InstrumentationRegistry.getInstrumentation()

    @Test fun tabsDetailsSearchAndSelectionRemainUsable(): Unit = runBlocking {
        assumeTrue("Manual UI seed required", File("/data/local/tmp/wt-seed").exists())
        val automation=instrumentation.uiAutomation
        automation.serviceInfo=automation.serviceInfo.apply {
            flags=flags or android.accessibilityservice.AccessibilityServiceInfo.FLAG_REPORT_VIEW_IDS
        }
        val profile = Graph.database.profileDao().active()!!
        Graph.settingsRepository.setLibrarySort("sort_album", "name")
        val dao = Graph.database.libraryDao()
        val fixtureId = "__walktape_ui_fixture"
        val browse=Graph.database.browseDao()
        val fixtureCreated=browse.playlistCount(profile.id)==0
        if (fixtureCreated) browse.replacePlaylist(
            PlaylistEntity(profile.id,fixtureId,"Fixture playlist (test UI)","fixture",false,null,null,2,200,null,null,1),
            listOf(PlaylistEntryEntity(profile.id,fixtureId,0,"fixture-song","Fixture first",null,null,100,null,null),
                PlaylistEntryEntity(profile.id,fixtureId,1,"fixture-song","Fixture repeat",null,null,100,null,null)))
        try {
        val params = PagingSource.LoadParams.Refresh<Int>(null, 10, false)
        val albums = (dao.albums(profile.id, "name", "%").load(params) as PagingSource.LoadResult.Page).data
        val artists = (dao.artists(profile.id, "%").load(params) as PagingSource.LoadResult.Page).data
        val songs = (dao.songs(profile.id, "title", "%").load(params) as PagingSource.LoadResult.Page).data
        val genres = (dao.genres(profile.id, "%").load(params) as PagingSource.LoadResult.Page).data
        instrumentation.startActivitySync(Intent(instrumentation.targetContext, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        awaitText("La mia musica")
        clickTab("Album")
        awaitText(albums.first().name)
        println("wave04-ui: albums")
        clickTab("Artisti")
        awaitText(artists.first().name)
        println("wave04-ui: artists")
        clickTab("Brani")
        awaitText(songs.first().title)
        println("wave04-ui: songs")
        clickTab("Generi")
        awaitText(genres.first().name)
        println("wave04-ui: genres")
        clickTab("Album")
        awaitText(albums.first().name)
        clickText(albums.first().name)
        awaitText(albums.first().artist ?: albums.first().name)
        println("wave04-ui: album detail")
        clickDescription("Indietro")
        awaitText(albums.first().name)
        val field = awaitNode { it.className?.toString() == "android.widget.EditText" }
        assertTrue(field.performAction(AccessibilityNodeInfo.ACTION_SET_TEXT, Bundle().apply {
            putCharSequence(AccessibilityNodeInfo.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE, "adele")
        }))
        // W12: programmatic SET_TEXT now focuses the field and opens the IME on this
        // Compose version; the keyboard hides the result rows from the a11y tree.
        dismissImeIfShown()
        awaitText("Adele • 2011")
        println("wave04-ui: search")
        clickDescription("Cancella ricerca")
        dismissImeIfShown()
        awaitText(albums.first().name)
        performOnClickable(awaitNode { it.text?.toString() == albums.first().name }, AccessibilityNodeInfo.ACTION_LONG_CLICK)
        awaitText("Selezionati: 1")
        clickDescription("Annulla selezione")
        clickText("Titolo")
        clickText("Anno")
        awaitText("Anno")
        kotlinx.coroutines.withTimeout(10000) {
            while (Graph.settingsRepository.librarySorts()["sort_album"] != "year") kotlinx.coroutines.delay(100)
        }
        println("wave04-ui: search clear, selection and sorting")
        clickTab("Panoramica")
        awaitText("Continua ascolto")
        println("wave04-ui: overview")
        clickTab("Playlist")
        val playlistPage=browse.playlists(BrowseQueries.list(BrowseKind.PLAYLIST,profile.id,LibraryFilter(),"name"))
            .load(PagingSource.LoadParams.Refresh<Int>(null,80,false)) as PagingSource.LoadResult.Page
        if (playlistPage.data.isNotEmpty()) {
            val p=playlistPage.data.first()
            awaitText(p.name)
            clickText(p.name)
            // W07 semantic: playlists owned by another user are read-only (owner != username).
            awaitText("Playlist di fixture: sola lettura.")
            if (fixtureCreated) {
                awaitText("Fixture first")
                awaitText("Fixture repeat")
            }
            clickDescription("Indietro")
            println("wave04-ui: playlist detail")
        }
        clickTab("Brani")
        clickText("Disponibili offline")
        awaitText("Nessun risultato per questa ricerca o questi filtri.")
        clickText("Disponibili offline")
        clickTab("Tutti")
        val searchField=awaitNode { it.className?.toString()=="android.widget.EditText" }
        assertTrue(searchField.performAction(AccessibilityNodeInfo.ACTION_SET_TEXT,Bundle().apply {
            putCharSequence(AccessibilityNodeInfo.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE,"adele")
        }))
        // UX01-T01: a song row in "Tutti" plays on tap. The keyboard, when shown, hides the rows
        // below the first results, so it is closed only if actually displayed (as above).
        dismissImeIfShown()
        clickSearchChip("SONG")
        val songTag = awaitNode {
            it.viewIdResourceName?.contains("library-search-song-") == true && it.isVisibleToUser
        }.viewIdResourceName!!
        val tapped = dao.songsByIds(profile.id, listOf(songTag.substringAfter("library-search-song-"))).single()
        val songRow = awaitNode { it.viewIdResourceName == songTag }
        // TalkBack reads one button: its text nodes are the title and the "type • artist" line.
        assertTrue(find(songRow) { it.text?.toString() == tapped.title } != null)
        assertTrue(find(songRow) { it.text?.toString() == listOfNotNull("Brani", tapped.artist).joinToString(" • ") } != null)
        performOnClickable(songRow, AccessibilityNodeInfo.ACTION_CLICK)
        val playing = kotlinx.coroutines.withTimeoutOrNull(30_000) {
            Graph.playback.state.first { state ->
                state.queue.any { it.isCurrent && it.mediaId == tapped.id } && state.isPlaying
            }
        }
        assertTrue("The song tapped in 'Tutti' must become the current item and play", playing != null)
        println("wave04-ui: search song plays on tap")
        withContext(Dispatchers.Main) { Graph.playback.controller.value?.let { if (it.playWhenReady) it.pause() } }
        // The tap leaves the tab, the query and the selection untouched.
        awaitText(tapped.title)
        assertTrue(find(instrumentation.uiAutomation.rootInActiveWindow) { it.text?.toString()?.startsWith("Selezionati") == true } == null)
        println("wave04-ui: offline filter and unified search")
        clickDescription("Cancella ricerca")
        clickTab("Brani")
        val genre=browse.genreNames(profile.id).first().firstOrNull()
        val year=browse.years(profile.id).first().firstOrNull()
        if (genre!=null && year!=null) {
            clickText("Genere")
            clickText(genre)
            clickText("Anno")
            clickText(year.toString())
            val expected=Graph.database.openHelper.readableDatabase.query(
                "SELECT title FROM song WHERE profileId=? AND genre=? AND year=? ORDER BY title COLLATE NOCASE,id LIMIT 1",
                arrayOf<Any>(profile.id,genre,year)).use { cursor -> if (cursor.moveToFirst()) cursor.getString(0) else null }
            awaitText(expected ?: "Nessun risultato per questa ricerca o questi filtri.")
            println("wave04-ui: genre and year filters")
        }
        } finally {
            if (fixtureCreated) browse.deletePlaylist(profile.id,fixtureId)
        }
    }

    /** UX01-T02: a song listed in a genre page plays right away when tapped. */
    @Test fun tappingASongInAGenrePagePlaysIt(): Unit = runBlocking {
        assumeTrue("Manual UI seed required", File("/data/local/tmp/wt-seed").exists())
        val automation=instrumentation.uiAutomation
        automation.serviceInfo=automation.serviceInfo.apply {
            flags=flags or android.accessibilityservice.AccessibilityServiceInfo.FLAG_REPORT_VIEW_IDS
        }
        val profile = Graph.database.profileDao().active()!!
        // Same source and order as the genre page: the first row it lists.
        val listed=Graph.database.browseDao().genreNames(profile.id).first().firstOrNull()?.let { genre ->
            (Graph.database.libraryDao().genreSongsPaging(profile.id,genre)
                .load(PagingSource.LoadParams.Refresh<Int>(null,1,false)) as PagingSource.LoadResult.Page<Int,SongEntity>)
                .data.firstOrNull()?.let { genre to it }
        }
        assumeTrue("Indexed profile must expose a genre with a song", listed!=null)
        val (genre, first) = listed!!
        try {
        instrumentation.startActivitySync(Intent(instrumentation.targetContext, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        awaitBridge("Connection ready") { it.connected }
        withContext(Dispatchers.Main) { Graph.playback.controller.value!!.let { it.pause(); it.clearMediaItems() } }
        clickTab("Generi")
        clickText(genre)
        // The genre page is a separate destination: its rows expose no resource id, so the row is read by title.
        clickText(first.title)
        awaitBridge("Tapping a song in a genre page must play it right away") { state ->
            state.queue.size==1 && state.queue[0].isCurrent && state.queue[0].mediaId==first.id && state.playWhenReady
        }
        } finally {
        withContext(Dispatchers.Main) { Graph.playback.controller.value?.let { it.pause(); it.clearMediaItems() } }
        }
    }

    /** UX01-T03: the Overview row plays immediately and its heart is a separate action. */
    @Test fun tappingAnOverviewFavoritePlaysItAndKeepsTheQueue(): Unit = runBlocking {
        assumeTrue("Use a clean test installation", Graph.database.profileDao().count() == 0)
        val context = instrumentation.targetContext
        val automation = instrumentation.uiAutomation
        automation.serviceInfo = automation.serviceInfo.apply {
            flags = flags or android.accessibilityservice.AccessibilityServiceInfo.FLAG_REPORT_VIEW_IDS
        }
        val wav = TestAudioEngine.wav(ShortArray(8_000 * 60))
        MockWebServer().apply {
            dispatcher = object : Dispatcher() {
                override fun dispatch(request: RecordedRequest): MockResponse =
                    when (request.url.encodedPath.substringAfterLast('/')) {
                        "stream.view" -> MockResponse.Builder()
                            .addHeader("Content-Type", "audio/wav").body(Buffer().write(wav)).build()
                        "ping.view", "star.view", "unstar.view", "scrobble.view" ->
                            MockResponse.Builder().body(
                                """{"subsonic-response":{"status":"ok","version":"1.16.1"}}"""
                            ).build()
                        else -> MockResponse.Builder().code(404).build()
                    }
            }
            start()
        }.use { server ->
            val login = Graph.profiles.addVerified(
                "UX01-T03 fixture", server.url("/").toString(), "fixture", "fixture-only", true
            )
            assertTrue("Fixture login must succeed", login is ApiResult.Success)
            val profileId = (login as ApiResult.Success).value
            val song = SongEntity(
                profileId, "ux01-t03-favorite", null, null, null,
                "Overview favorite fixture", null, "Fixture artist", null, null,
                1, 1, null, null, null, 60, 128, "wav", "audio/wav", wav.size.toLong(),
                null, null, null, null
            )
            val guest = ArtistEntity(profileId, "guest/right", "Guest fixture", null, 1)
            val otherGuest = guest.copy(id = "guest/wrong")
            val curator = ArtistEntity(profileId, "curator", "Compilation curator fixture", null, 1)
            val compilation = AlbumEntity(profileId, "compilation/right", "Compilation fixture",
                curator.name, curator.id, null, 1, 60, null, null, null, true, null)
            val otherCompilation = compilation.copy(id = "compilation/wrong", artistId = otherGuest.id)
            val guestAlbum = compilation.copy(id = "guest-album", name = "Guest solo fixture",
                artist = guest.name, artistId = guest.id, isCompilation = false)
            val tail = song.copy(id = "ux01-t03-tail", title = "Queue tail Beyoncé fixture",
                artist = guest.name, artistId = guest.id, album = compilation.name,
                albumId = compilation.id, albumArtist = curator.name)
            val library = Graph.database.libraryDao()
            val favorites = Graph.starRepository()
            try {
                library.upsertArtists(listOf(guest, otherGuest, curator))
                library.upsertAlbums(listOf(compilation, otherCompilation, guestAlbum))
                library.upsertSongs(listOf(song, tail))
                Graph.networkGate.awaitReady()
                assertNull(favorites.setStarred(profileId, StarRepository.Kind.SONG, song.id, true))
                instrumentation.startActivitySync(Intent(context, MainActivity::class.java)
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
                awaitBridge("Fixture playback must start with an empty queue") {
                    it.connected && !it.hasMedia && !it.playWhenReady
                }

                fun favoriteRow() = awaitNode {
                    it.viewIdResourceName?.endsWith("library-song-${song.id}") == true && it.isVisibleToUser
                }
                val row = favoriteRow()
                assertNull(find(instrumentation.uiAutomation.rootInActiveWindow) {
                    it.isVisibleToUser && it.contentDescription?.toString() == context.getString(R.string.player_open)
                })
                assertTrue("Favorite row must be clickable", row.isClickable)
                assertTrue(find(row) { it.text?.contains(song.title) == true } != null)
                assertTrue(find(row) { it.text?.contains("Fixture artist") == true } != null)
                val heartLabel = context.getString(R.string.favorite_remove)
                val heart = awaitNode { node ->
                    node.isVisibleToUser && node.isClickable &&
                        (node.contentDescription?.toString() == heartLabel ||
                            node.parent?.viewIdResourceName == row.viewIdResourceName &&
                            find(node) { it.contentDescription?.toString() == heartLabel } != null)
                }
                assertTrue("Heart must be a separate clickable control", heart != row)
                assertTrue(heart.performAction(AccessibilityNodeInfo.ACTION_CLICK))
                withTimeout(30_000) {
                    while (library.songsByIds(profileId, listOf(song.id)).single().starred != null) delay(100)
                }
                val afterHeart = Graph.playback.state.value
                assertTrue("Removing a favorite must not start playback",
                    !afterHeart.hasMedia && !afterHeart.playWhenReady)

                assertNull(favorites.setStarred(profileId, StarRepository.Kind.SONG, song.id, true))
                assertTrue(favoriteRow().performAction(AccessibilityNodeInfo.ACTION_CLICK))
                awaitBridge("Tapping the favorite must start it from an empty queue") { state ->
                    state.isPlaying && state.queue.singleOrNull()?.let {
                        it.isCurrent && it.mediaId == song.id
                    } == true
                }

                withContext(Dispatchers.Main) { Graph.playback.appendToQueue(listOf(tail)) }
                awaitBridge("Fixture queue must contain the original occurrence and its tail") { state ->
                    state.queue.map { it.mediaId } == listOf(song.id, tail.id) && state.queue.first().isCurrent
                }
                val before = Graph.playback.state.value.queue
                assertTrue(favoriteRow().performAction(AccessibilityNodeInfo.ACTION_CLICK))
                awaitBridge("Tapping the favorite must insert and play it without replacing the queue") { state ->
                    val queue = state.queue
                    queue.size == 3 && queue[0].entryId == before[0].entryId &&
                        queue[2].entryId == before[1].entryId && queue[1].mediaId == song.id &&
                        queue[1].isCurrent && state.isPlaying
                }
                verifySearchPlaybackAndClearing(tail)
                verifyMiniPlayer(tail)
                verifyMetadataNavigation(tail, guestAlbum.name, curator.name)
            } finally {
                try {
                    withContext(Dispatchers.Main) {
                        Graph.playback.controller.value?.let { it.pause(); it.clearMediaItems() }
                    }
                    favorites.setStarred(profileId, StarRepository.Kind.SONG, song.id, false)
                } finally {
                    Graph.profiles.remove(profileId)
                }
            }
        }
    }

    private suspend fun verifyMiniPlayer(song: SongEntity) {
        val context = instrumentation.targetContext
        val openPlayer = context.getString(R.string.player_open)
        val playerTitle = context.getString(R.string.player_title)
        val searchTag = "library-search-song-${song.id}"
        withContext(Dispatchers.Main) {
            Graph.playback.controller.value!!.apply {
                pause()
                seekTo(1_500)
            }
        }
        awaitBridge("Fixture must have a nonzero paused position") {
            it.songId == song.id && !it.playWhenReady && it.positionMs in 1_500..1_999
        }
        val paused = Graph.playback.state.value
        val metadata = awaitNode { node ->
            node.isVisibleToUser && node.isClickable && node.actionList.any {
                it.id == AccessibilityNodeInfo.ACTION_CLICK && it.label?.toString() == openPlayer
            }
        }
        for (text in listOf(song.title, checkNotNull(song.artist))) {
            assertTrue("Metadata action must expose $text", find(metadata) {
                it.text?.contains(text) == true
            } != null)
        }
        val bounds = Rect().also(metadata::getBoundsInScreen)
        val minTarget = 48 * context.resources.displayMetrics.density
        assertTrue("Metadata action must be at least 48 dp", bounds.width() >= minTarget - 1 &&
            bounds.height() >= minTarget - 1)
        performOnClickable(metadata, AccessibilityNodeInfo.ACTION_CLICK)
        awaitText(playerTitle)
        assertNull(find(instrumentation.uiAutomation.rootInActiveWindow) {
            it.isVisibleToUser && it.contentDescription?.toString() == openPlayer
        })
        instrumentation.sendKeyDownUpSync(KeyEvent.KEYCODE_BACK)
        awaitNode { it.isVisibleToUser && it.viewIdResourceName?.endsWith(searchTag) == true }
        awaitNode { it.isVisibleToUser && it.contentDescription?.toString() == openPlayer }
        val returned = Graph.playback.state.value
        assertEquals(paused.queue, returned.queue)
        assertEquals(paused.itemKey, returned.itemKey)
        assertEquals(paused.positionMs, returned.positionMs)
        assertEquals(paused.playWhenReady, returned.playWhenReady)
        assertEquals(paused.isPlaying, returned.isPlaying)

        clickDescription(context.getString(R.string.playback_previous))
        awaitBridge("Previous must move to the preceding occurrence") { it.itemKey != paused.itemKey }
        clickDescription(context.getString(R.string.playback_next))
        awaitBridge("Next must return to the fixture track") { it.itemKey == paused.itemKey }
        clickDescription(context.getString(R.string.playback_play))
        awaitBridge("Play must resume the fixture track") { it.songId == song.id && it.isPlaying }
        clickDescription(context.getString(R.string.playback_pause))
        awaitBridge("Pause must leave the fixture track paused") { it.songId == song.id && !it.playWhenReady }
        awaitNode { it.isVisibleToUser && it.viewIdResourceName?.endsWith(searchTag) == true }
        awaitNode { it.isVisibleToUser && it.contentDescription?.toString() == openPlayer }
    }

    private suspend fun verifyMetadataNavigation(song: SongEntity, guestAlbum: String, curator: String) {
        val context = instrumentation.targetContext
        val songArtistLink = context.getString(R.string.metadata_open_artist, song.artist)
        val songAlbumLink = context.getString(R.string.metadata_open_album, song.album)
        val curatorLink = context.getString(R.string.metadata_open_artist, curator)
        val back = context.getString(R.string.action_back)
        withContext(Dispatchers.Main) { Graph.playback.controller.value!!.pause() }
        awaitBridge("Fixture must be paused on the compilation track") {
            it.songId == song.id && !it.playWhenReady
        }
        val paused = Graph.playback.state.value
        fun assertPlaybackPreserved() {
            val actual = Graph.playback.state.value
            assertEquals(paused.queue, actual.queue)
            assertEquals(paused.itemKey, actual.itemKey)
            assertTrue(!actual.playWhenReady)
            assertTrue("Browsing must not seek", kotlin.math.abs(paused.positionMs - actual.positionMs) <= 1_000)
        }

        val query = "fixture beyonce"
        val field = awaitNode { it.className?.toString() == "android.widget.EditText" }
        assertTrue(field.performAction(AccessibilityNodeInfo.ACTION_SET_TEXT, Bundle().apply {
            putCharSequence(AccessibilityNodeInfo.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE, query)
        }))
        dismissImeIfShown()
        clickText(songArtistLink)
        awaitText(guestAlbum) // Same-named artist has no such album.
        clickDescription(back)
        awaitText(song.title)
        awaitText(query)
        assertPlaybackPreserved()

        clickDescription(context.getString(R.string.player_open))
        val details = context.getString(R.string.song_details)
        clickScrollableText(details)
        clickText(songArtistLink)
        awaitText(guestAlbum)
        clickDescription(back)
        clickText(songAlbumLink)
        awaitText(context.getString(R.string.playback_play_album)) // Only the intended album contains tracks.
        awaitText(song.title)
        clickText(curatorLink)
        awaitText(curator)
        clickDescription(back)
        awaitText(song.title)
        clickDescription(back)
        awaitText(songAlbumLink)
        assertPlaybackPreserved()
        assertTrue(instrumentation.uiAutomation.performGlobalAction(
            android.accessibilityservice.AccessibilityService.GLOBAL_ACTION_BACK))

        clickScrollableText(context.getString(R.string.queue_open, paused.queue.size), fromStart = true)
        val entry = paused.queue.single { it.isCurrent }
        val row = awaitNode {
            it.isVisibleToUser && it.viewIdResourceName?.endsWith("queue-row-${entry.entryId.replace('/', '_')}") == true
        }
        val actions = find(row) { it.contentDescription?.toString() == context.getString(R.string.queue_row_actions) }
        performOnClickable(checkNotNull(actions), AccessibilityNodeInfo.ACTION_CLICK)
        clickText(songAlbumLink)
        awaitText(context.getString(R.string.playback_play_album))
        Graph.database.libraryDao().deleteAlbums(song.profileId, listOf(checkNotNull(song.albumId)))
        awaitText(context.getString(R.string.metadata_unavailable))
        clickDescription(back)
        awaitNode { it.isVisibleToUser && it.viewIdResourceName == row.viewIdResourceName }
        assertPlaybackPreserved()
    }

    private fun clickScrollableText(text: String, fromStart: Boolean = false) {
        val automation = instrumentation.uiAutomation
        fun scroll(action: Int) = find(automation.rootInActiveWindow) {
            it.isVisibleToUser && it.isScrollable && (it.actions and action) != 0
        }?.performAction(action) == true

        if (fromStart) repeat(6) {
            if (scroll(AccessibilityNodeInfo.ACTION_SCROLL_BACKWARD)) SystemClock.sleep(300)
        }
        repeat(8) {
            automation.clearCache()
            val node = find(automation.rootInActiveWindow) {
                it.isVisibleToUser && (it.text?.toString() == text || it.contentDescription?.toString() == text)
            }
            if (node != null) {
                performOnClickable(node, AccessibilityNodeInfo.ACTION_CLICK)
                return
            }
            scroll(AccessibilityNodeInfo.ACTION_SCROLL_FORWARD)
            SystemClock.sleep(350)
        }
        error("Control not found while scrolling: $text")
    }

    private suspend fun verifySearchPlaybackAndClearing(song: SongEntity) {
        fun setQuery(query: String) {
            val field = awaitNode { it.className?.toString() == "android.widget.EditText" }
            assertTrue(field.performAction(AccessibilityNodeInfo.ACTION_SET_TEXT, Bundle().apply {
                putCharSequence(AccessibilityNodeInfo.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE, query)
            }))
        }
        fun searchSong() = awaitNode {
            it.viewIdResourceName?.endsWith("library-search-song-${song.id}") == true && it.isVisibleToUser
        }

        // Enter from the Overview with a case/accent-insensitive, reordered query.
        setQuery("fixture beyonce")
        dismissImeIfShown()
        awaitNode { it.viewIdResourceName?.endsWith("library-search-heading-SONG") == true && it.isVisibleToUser }
        val before = Graph.playback.state.value.queue
        performOnClickable(searchSong(), AccessibilityNodeInfo.ACTION_CLICK)
        awaitBridge("Grouped song tap must preserve the existing queue and start the chosen song") { state ->
            val queue = state.queue
            queue.size == before.size + 1 && queue.filterNot { it.isCurrent }.map { it.entryId } ==
                before.map { it.entryId } && queue.any { it.isCurrent && it.mediaId == song.id } && state.isPlaying
        }

        clickSearchChip("SONG")
        searchSong()
        setQuery("no matching track")
        setQuery("still no match")
        dismissImeIfShown()
        awaitText("Nessun risultato per questa ricerca o questi filtri.")
        val root = instrumentation.uiAutomation.rootInActiveWindow
        assertNull(find(root) { it.viewIdResourceName?.endsWith("library-search-song-${song.id}") == true })
        clickDescription("Cancella ricerca")
        searchSong()
        assertNull(find(instrumentation.uiAutomation.rootInActiveWindow) {
            it.viewIdResourceName?.endsWith("library-search-kind-SONG") == true
        })
    }

    private fun clickSearchChip(kind: String) = performOnClickable(awaitNode {
        it.viewIdResourceName?.endsWith("library-search-kind-$kind") == true && it.isVisibleToUser
    }, AccessibilityNodeInfo.ACTION_CLICK)

    private suspend fun awaitBridge(message: String, condition: (PlaybackSnapshot) -> Boolean) {
        val matched = withTimeoutOrNull(30_000) { Graph.playback.state.first { condition(it) } }
        assertTrue(message, matched != null)
    }

    private fun awaitText(text: String) = awaitNode { it.text?.toString()?.equals(text,ignoreCase=true) == true }
    private fun clickText(text: String) = performOnClickable(awaitText(text), AccessibilityNodeInfo.ACTION_CLICK)
    private fun clickDescription(text: String) = performOnClickable(awaitNode { it.contentDescription?.toString() == text }, AccessibilityNodeInfo.ACTION_CLICK)

    private fun clickTab(text: String) {
        awaitText("La mia musica")
        val deadline = SystemClock.uptimeMillis() + 60000
        var attempt = 0
        while (SystemClock.uptimeMillis() < deadline) {
            val root = instrumentation.uiAutomation.rootInActiveWindow
            if (root == null) { SystemClock.sleep(500); continue }
            val wait = find(root) { it.packageName?.toString() == "android" && it.text?.toString() == "Wait" }
            if (wait != null) {
                wait.performAction(AccessibilityNodeInfo.ACTION_CLICK)
                SystemClock.sleep(800)
                continue
            }
            find(root) { node ->
                node.text?.toString()?.equals(text, ignoreCase = true) == true &&
                    node.isVisibleToUser && hasClickableAncestor(node)
            }?.let { if (clickIfStillClickable(it)) return }
            find(root) { it.viewIdResourceName?.endsWith("library-tabs") == true }?.let { tabs ->
                find(tabs) { node ->
                    node.text?.toString()?.equals(text, ignoreCase = true) == true && hasClickableAncestor(node)
                }?.let { if (clickIfStillClickable(it)) return }
                val direction = if (attempt % 12 < 6) AccessibilityNodeInfo.ACTION_SCROLL_FORWARD
                    else AccessibilityNodeInfo.ACTION_SCROLL_BACKWARD
                swipeTabStrip(tabs, direction)
            }
            attempt++
            SystemClock.sleep(500)
        }
        error("Expected tab '$text' did not appear")
    }

    /**
     * W12: recomposition between find() and performAction can stale the node and make the
     * click return false; retry through the caller's find/swipe loop instead of failing.
     * The deadline in clickTab still bounds the total wait.
     */
    private fun clickIfStillClickable(node: AccessibilityNodeInfo): Boolean {
        var target: AccessibilityNodeInfo? = node
        while (target != null) {
            if (target.isClickable) {
                return try { target.performAction(AccessibilityNodeInfo.ACTION_CLICK) }
                catch (_: IllegalStateException) { false }
            }
            target = target.parent
        }
        return false
    }

    private fun swipeTabStrip(tabs: AccessibilityNodeInfo, direction: Int) {
        val screen=android.graphics.Rect()
        tabs.getBoundsInScreen(screen)
        val start=screen.left+screen.width()*(if(direction==AccessibilityNodeInfo.ACTION_SCROLL_BACKWARD) 0.15f else 0.85f)
        val end=screen.left+screen.width()*(if(direction==AccessibilityNodeInfo.ACTION_SCROLL_BACKWARD) 0.85f else 0.15f)
        val y=screen.exactCenterY()
        val down=SystemClock.uptimeMillis()
        fun send(action:Int,x:Float) {
            val event=android.view.MotionEvent.obtain(down,SystemClock.uptimeMillis(),action,x,y,0)
            event.source=android.view.InputDevice.SOURCE_TOUCHSCREEN
            instrumentation.uiAutomation.injectInputEvent(event,true)
            event.recycle()
        }
        send(android.view.MotionEvent.ACTION_DOWN,start)
        for (step in 1..6) { SystemClock.sleep(35); send(android.view.MotionEvent.ACTION_MOVE,start+(end-start)*step/6) }
        send(android.view.MotionEvent.ACTION_UP,end)
    }

    private fun hasClickableAncestor(node: AccessibilityNodeInfo): Boolean {
        var target: AccessibilityNodeInfo?=node
        while (target!=null) { if (target.isClickable) return true; target=target.parent }
        return false
    }

    private fun performOnClickable(node: AccessibilityNodeInfo, action: Int) {
        var target: AccessibilityNodeInfo? = node
        while (target != null) {
            if ((action == AccessibilityNodeInfo.ACTION_CLICK && target.isClickable) ||
                (action == AccessibilityNodeInfo.ACTION_LONG_CLICK && target.isLongClickable)) {
                assertTrue("Accessible action must succeed", target.performAction(action))
                return
            }
            target = target.parent
        }
        error("No accessible action target")
    }

    private fun awaitNode(predicate: (AccessibilityNodeInfo) -> Boolean): AccessibilityNodeInfo {
        val deadline = SystemClock.uptimeMillis() + 30000
        while (SystemClock.uptimeMillis() < deadline) {
            val root=instrumentation.uiAutomation.rootInActiveWindow
            val systemDialog=find(root) { it.packageName?.toString()=="android" &&
                (it.text?.toString()?.contains("Quickstep isn't responding")==true ||
                    it.text?.toString()?.contains("System UI isn't responding")==true) }
            if (systemDialog!=null) {
                find(root) { it.text?.toString()=="Wait" }?.performAction(AccessibilityNodeInfo.ACTION_CLICK)
                println("wave04-ui: system ANR dialog observed; waiting")
                SystemClock.sleep(500)
                continue
            }
            find(root, predicate)?.let { return it }
            // W12: heavy recomposition (e.g. selection mode flipping every row) can leave
            // the accessibility tree stale/empty; the documented remedy is clearing the
            // UiAutomation cache before the next poll (same as the W05 selection tests).
            instrumentation.uiAutomation.clearCache()
            SystemClock.sleep(250)
        }
        // W12 diagnostics: what was actually visible when the wait expired.
        val root = instrumentation.uiAutomation.rootInActiveWindow
        val visible = StringBuilder()
        fun collect(node: AccessibilityNodeInfo?) {
            if (node == null) return
            if (node.isVisibleToUser) {
                (node.text ?: node.contentDescription)?.toString()?.let { visible.append(it).append(" | ") }
            }
            repeat(node.childCount) { collect(node.getChild(it)) }
        }
        collect(root)
        error("Expected UI element did not appear; visible: $visible")
    }

    private fun find(node: AccessibilityNodeInfo?, predicate: (AccessibilityNodeInfo) -> Boolean): AccessibilityNodeInfo? {
        if (node == null) return null
        if (predicate(node)) return node
        repeat(node.childCount) { find(node.getChild(it), predicate)?.let { found -> return found } }
        return null
    }

    /** Closes the soft keyboard only when it is actually shown (BACK is never sent blindly). */
    private fun dismissImeIfShown() {
        val shown = android.os.ParcelFileDescriptor.AutoCloseInputStream(
            instrumentation.uiAutomation.executeShellCommand("dumpsys input_method")).use {
            it.readBytes().decodeToString().contains("mInputShown=true")
        }
        if (shown) {
            instrumentation.uiAutomation.executeShellCommand("input keyevent 4")
            SystemClock.sleep(600)
        }
    }
}
