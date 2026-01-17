package com.example.gamesuggester.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gamesuggester.ui.screens.DetailScreen
import com.example.gamesuggester.ui.screens.GameListScreen
import com.example.gamesuggester.ui.screens.GenreScreen
import com.example.gamesuggester.ui.screens.SettingsScreen

@Composable
fun App(vm: NavVm) {
    val nav = rememberNavController()

    NavHost(navController = nav, startDestination = "genres") {

        composable("genres") {
            GenreScreen(
                onGenreClick = { genre ->
                    vm.selectGenre(genre)
                    nav.navigate("list")
                },
                onToggleDarkMode = { vm.toggleDarkTheme() },
                onOpenSettings = { nav.navigate("settings") }
            )
        }

        composable("list") {
            val g = vm.selectedGenre
            GameListScreen(
                genre = g,
                onBack = { nav.popBackStack() },
                onGameClick = { id ->
                    vm.selectGame(id)
                    nav.navigate("detail")
                },
                onToggleDarkMode = { vm.toggleDarkTheme() },
                onOpenSettings = { nav.navigate("settings") },
                isBookmarked = { id -> vm.isFavorite(id) },
                onToggleBookmark = { id -> vm.toggleFavorite(id) }
            )
        }

        composable("detail") {
            val id = vm.selectedGameId.orEmpty()
            DetailScreen(
                gameId = id,
                onBack = {
                    vm.clearGame()
                    nav.popBackStack()
                }
            )
        }

        composable("settings") {
            SettingsScreen(
                onToggleDarkMode = { vm.toggleDarkTheme() },
                onBackToStore = {
                    nav.navigate("genres") {
                        popUpTo("genres") { inclusive = false }
                    }
                }
            )
        }
    }
}
