package com.example.gamesuggester.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.gamesuggester.data.FakeRepo
import com.example.gamesuggester.model.Genre

class NavVm : ViewModel() {
    var selectedGenre by mutableStateOf<Genre?>(null)
        private set

    var selectedGameId by mutableStateOf<String?>(null)
        private set

    // Favorites (in-memory)
    var favorites by mutableStateOf(setOf<String>())
        private set

    // Search text for list screen
    var searchText by mutableStateOf("")

    // 🌙 THEME STATE
    var darkTheme by mutableStateOf(true)
        private set

    fun toggleDarkTheme() {
        darkTheme = !darkTheme
    }

    fun selectGenre(g: Genre) { selectedGenre = g; searchText = "" }
    fun selectGame(id: String) { selectedGameId = id }
    fun clearGame() { selectedGameId = null }

    fun toggleFavorite(id: String) {
        favorites = if (favorites.contains(id)) favorites - id else favorites + id
    }

    fun isFavorite(id: String) = favorites.contains(id)

    fun randomGameId(onlyInSelectedGenre: Boolean = false): String? {
        val pool = if (onlyInSelectedGenre && selectedGenre != null) {
            FakeRepo.getGamesBy(selectedGenre!!)
        } else {
            FakeRepo.allGames()
        }
        return pool.shuffled().firstOrNull()?.id
    }
}
