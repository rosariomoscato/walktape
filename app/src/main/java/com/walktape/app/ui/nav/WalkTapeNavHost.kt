package com.walktape.app.ui.nav

import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import android.net.Uri
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.walktape.app.Graph
import com.walktape.app.ui.components.MetadataKind
import com.walktape.app.ui.components.MetadataNavigation
import com.walktape.app.ui.components.isAvailable
import com.walktape.app.ui.screens.backup.BackupScreen
import com.walktape.app.ui.screens.diagnostics.DiagnosticsScreen
import com.walktape.app.ui.screens.library.AlbumDetailScreen
import com.walktape.app.ui.screens.library.ArtistDetailScreen
import com.walktape.app.ui.screens.library.GenreDetailScreen
import com.walktape.app.ui.screens.library.LibraryScreen
import com.walktape.app.ui.screens.library.PlaylistDetailScreen
import com.walktape.app.ui.screens.player.PlayerScreen
import com.walktape.app.ui.screens.profiles.ProfilesScreen
import com.walktape.app.ui.screens.settings.SettingsScreen
import com.walktape.app.ui.screens.updates.UpdateScreen
import kotlinx.coroutines.launch

object Routes {
    const val HOME = "home"
    const val SETTINGS = "settings"
    const val DIAGNOSTICS = "diagnostics"
    const val PROFILES = "profiles"
    const val PLAYER = "player"
    const val BACKUP = "backup"
    const val UPDATE = "update"
    const val METADATA_PROFILE = "metadataProfile"
    const val ALBUM = "album/{id}?metadataProfile={metadataProfile}"
    const val ARTIST = "artist/{id}?metadataProfile={metadataProfile}"
    const val GENRE = "genre/{name}"
    const val PLAYLIST = "playlist/{id}"
    fun album(id: String) = "album/${Uri.encode(id)}"
    fun artist(id: String) = "artist/${Uri.encode(id)}"
    fun genre(name: String) = "genre/${Uri.encode(name)}"
    fun playlist(id: String) = "playlist/${Uri.encode(id)}"
}

@Composable
fun WalkTapeNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val scope = rememberCoroutineScope()
    MetadataNavigation(onOpen = { link ->
        val source = navController.currentBackStackEntry
        scope.launch {
            val db = Graph.database
            if (!link.isAvailable(db.libraryDao()) { db.profileDao().active()?.id }) return@launch
            if (source != navController.currentBackStackEntry ||
                source?.lifecycle?.currentState != Lifecycle.State.RESUMED) return@launch
            val route = when (link.kind) {
                MetadataKind.ARTIST -> Routes.artist(link.id)
                MetadataKind.ALBUM -> Routes.album(link.id)
            }
            navController.navigate("$route?${Routes.METADATA_PROFILE}=${link.profileId}")
        }
    }) {
        WalkTapeRoutes(navController, modifier)
    }
}

@Composable
private fun WalkTapeRoutes(navController: NavHostController, modifier: Modifier) {
    val metadataArgs = listOf(navArgument(Routes.METADATA_PROFILE) {
        type = NavType.LongType
        defaultValue = 0L
    })
    NavHost(
        navController = navController,
        startDestination = Routes.HOME,
        modifier = modifier
    ) {
        composable(Routes.HOME) {
            LibraryScreen(
                onOpenProfiles = { navController.navigate(Routes.PROFILES) },
                onOpenAlbum = { navController.navigate(Routes.album(it)) },
                onOpenArtist = { navController.navigate(Routes.artist(it)) },
                onOpenGenre = { navController.navigate(Routes.genre(it)) },
                onOpenPlaylist = { navController.navigate(Routes.playlist(it)) }
            )
        }
        composable(Routes.SETTINGS) {
            SettingsScreen(
                onOpenDiagnostics = { navController.navigate(Routes.DIAGNOSTICS) },
                onOpenProfiles = { navController.navigate(Routes.PROFILES) },
                onOpenBackup = { navController.navigate(Routes.BACKUP) },
                onOpenUpdates = { navController.navigate(Routes.UPDATE) }
            )
        }
        composable(Routes.DIAGNOSTICS) {
            DiagnosticsScreen(onBack = { navController.popBackStack() })
        }
        composable(Routes.PROFILES) { ProfilesScreen(onBack = { navController.popBackStack() }) }
        composable(Routes.BACKUP) { BackupScreen(onBack = { navController.popBackStack() }) }
        composable(Routes.UPDATE) { UpdateScreen(onBack = { navController.popBackStack() }) }
        composable(Routes.PLAYER) { PlayerScreen(onBack = { navController.popBackStack() }) }
        composable(Routes.ALBUM, arguments = metadataArgs) { entry ->
            AlbumDetailScreen(
                albumId = entry.arguments?.getString("id") ?: "",
                onBack = { navController.popBackStack() },
                metadataProfile = entry.arguments?.getLong(Routes.METADATA_PROFILE)?.takeIf { it > 0 },
            )
        }
        composable(Routes.ARTIST, arguments = metadataArgs) { entry ->
            ArtistDetailScreen(
                artistId = entry.arguments?.getString("id") ?: "",
                onBack = { navController.popBackStack() },
                onOpenAlbum = { navController.navigate(Routes.album(it)) },
                metadataProfile = entry.arguments?.getLong(Routes.METADATA_PROFILE)?.takeIf { it > 0 },
            )
        }
        composable(Routes.GENRE) { entry ->
            val name = entry.arguments?.getString("name") ?: ""
            GenreDetailScreen(genre = name, onBack = { navController.popBackStack() })
        }
        composable(Routes.PLAYLIST) { entry ->
            PlaylistDetailScreen(entry.arguments?.getString("id") ?: "", onBack = { navController.popBackStack() })
        }
    }
}
