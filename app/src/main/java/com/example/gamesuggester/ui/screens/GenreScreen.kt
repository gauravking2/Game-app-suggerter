package com.example.gamesuggester.ui.screens
import androidx.compose.ui.res.painterResource
import com.example.gamesuggester.R

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.SportsEsports
import androidx.compose.material3.*
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.gamesuggester.data.FakeRepo
import com.example.gamesuggester.model.Genre
import com.example.gamesuggester.ui.theme.GreenAccent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GenreScreen(
    onGenreClick: (Genre) -> Unit,
    onToggleDarkMode: () -> Unit,
    onOpenSettings: () -> Unit
) {
    val bg = MaterialTheme.colorScheme.background
    val allGenres = remember { Genre.values().toList() }

    var isSearching by rememberSaveable { mutableStateOf(false) }
    var searchQuery by rememberSaveable { mutableStateOf("") }

    val genres = remember(allGenres, searchQuery) {
        if (searchQuery.isBlank()) allGenres
        else allGenres.filter { it.title.contains(searchQuery, ignoreCase = true) }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(bg)
    ) {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                StoreTopBar(
                    isSearching = isSearching,
                    searchQuery = searchQuery,
                    onSearchQueryChange = { searchQuery = it },
                    onSearchToggle = {
                        isSearching = !isSearching
                        if (!isSearching) searchQuery = ""
                    }
                )
            },
            bottomBar = { StoreBottomBar(onToggleDarkMode, onOpenSettings) }
        ) { innerPadding ->

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 10.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 80.dp)
            ) {
                items(genres) { genre ->
                    GenreStoreCard(
                        genre = genre,
                        onClick = { onGenreClick(genre) }
                    )
                }
            }
        }
    }
}

/* ---------- TOP BAR WITH ANIMATED SEARCH ---------- */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun StoreTopBar(
    isSearching: Boolean,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    onSearchToggle: () -> Unit
) {
    val surface = MaterialTheme.colorScheme.surface
    val onSurface = MaterialTheme.colorScheme.onSurface

    TopAppBar(
        modifier = Modifier.background(
            Brush.horizontalGradient(
                listOf(
                    surface,
                    surface.copy(alpha = 0.98f),
                    surface.copy(alpha = 0.96f)
                )
            )
        ),
        colors = topAppBarColors(
            containerColor = Color.Transparent,
            titleContentColor = onSurface,
            navigationIconContentColor = onSurface,
            actionIconContentColor = onSurface
        ),
        title = {
            AnimatedContent(
                targetState = isSearching,
                label = "genreTopBarSearch"
            ) { searching ->
                if (searching) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = onSearchQueryChange,
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(999.dp)),
                        placeholder = { Text("Search genres") },
                        shape = RoundedCornerShape(999.dp),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = surface.copy(alpha = 0.9f),
                            unfocusedContainerColor = surface.copy(alpha = 0.9f),
                            disabledContainerColor = surface.copy(alpha = 0.9f),
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,
                            disabledIndicatorColor = Color.Transparent
                        )
                    )
                } else {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            modifier = Modifier.size(34.dp),
                            shape = RoundedCornerShape(10.dp),
                            color = Color.White
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Image(
                                    painter = painterResource(id = R.drawable.store_logo),
                                    contentDescription = "Store Logo",
                                    modifier = Modifier.size(22.dp)
                                )


                            }
                        }
                        Spacer(Modifier.width(10.dp))
                        Text(
                            text = "STORE",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.ExtraBold
                            )
                        )
                    }
                }
            }
        },
        navigationIcon = {}, // no back icon on home
        actions = {
            if (!isSearching) {
                IconButton(onClick = { /* bookmark */ }) {
                    Icon(
                        imageVector = Icons.Outlined.BookmarkBorder,
                        contentDescription = "Bookmark"
                    )
                }
            }
            IconButton(onClick = onSearchToggle) {
                Icon(
                    imageVector = Icons.Filled.Search,
                    contentDescription = "Search"
                )
            }
        }
    )
}

/* ---------- BOTTOM BAR ---------- */

@Composable
private fun StoreBottomBar(
    onToggleDarkMode: () -> Unit,
    onOpenSettings: () -> Unit
) {
    val unselected = Color(0xFF8A8A8A)

    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        NavigationBarItem(
            selected = true,
            onClick = { },
            icon = { Icon(Icons.Outlined.Home, contentDescription = "Store") },
            label = { Text("Store") },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = Color(0xFFCDC2FF),
                selectedIconColor = Color.White,
                selectedTextColor = Color.White,
                unselectedIconColor = unselected,
                unselectedTextColor = unselected
            )
        )

        NavigationBarItem(
            selected = false,
            onClick = onToggleDarkMode,
            icon = { Icon(Icons.Outlined.DarkMode, contentDescription = "Dark Mode") },
            label = { Text("Dark Mode") },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = Color.Transparent,
                selectedIconColor = MaterialTheme.colorScheme.onSurface,
                selectedTextColor = MaterialTheme.colorScheme.onSurface,
                unselectedIconColor = unselected,
                unselectedTextColor = unselected
            )
        )

        NavigationBarItem(
            selected = false,
            onClick = onOpenSettings,
            icon = { Icon(Icons.Outlined.Settings, contentDescription = "Settings") },
            label = { Text("Settings") },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = Color.Transparent,
                selectedIconColor = MaterialTheme.colorScheme.onSurface,
                selectedTextColor = MaterialTheme.colorScheme.onSurface,
                unselectedIconColor = unselected,
                unselectedTextColor = unselected
            )
        )
    }
}

/* ---------- GENRE CARD ---------- */

@Composable
private fun GenreStoreCard(
    genre: Genre,
    onClick: () -> Unit
) {
    val heroGame = FakeRepo.getGamesBy(genre).firstOrNull()
    val imageUrl = heroGame?.posterUrl ?: genre.bgUrl

    val surface = MaterialTheme.colorScheme.surface
    val onSurface = MaterialTheme.colorScheme.onSurface

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        color = surface,
        shape = RoundedCornerShape(26.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = genre.title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.ExtraBold,
                    color = onSurface,
                    modifier = Modifier.weight(1f)
                )

                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = Color.Transparent,
                    border = ButtonDefaults.outlinedButtonBorder.copy(
                        brush = Brush.linearGradient(listOf(GreenAccent, GreenAccent))
                    )
                ) {
                    Text(
                        text = "View",
                        color = GreenAccent,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            Image(
                painter = rememberAsyncImagePainter(imageUrl),
                contentDescription = genre.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp)
                    .clip(RoundedCornerShape(22.dp)),
                contentScale = ContentScale.Crop
            )
        }
    }
}
