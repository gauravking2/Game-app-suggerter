package com.example.gamesuggester.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.gamesuggester.R
import com.example.gamesuggester.data.FakeRepo
import com.example.gamesuggester.model.Game
import com.example.gamesuggester.model.Genre

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameListScreen(
    genre: Genre?,
    onBack: () -> Unit,
    onGameClick: (String) -> Unit,
    onToggleDarkMode: () -> Unit,
    onOpenSettings: () -> Unit,
    isBookmarked: (String) -> Boolean,
    onToggleBookmark: (String) -> Unit
) {
    val allGames = remember(genre) {
        if (genre != null) FakeRepo.getGamesBy(genre) else FakeRepo.allGames()
    }

    var isSearching by rememberSaveable { mutableStateOf(false) }
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var showBookmarksOnly by rememberSaveable { mutableStateOf(false) }

    val games = remember(allGames, searchQuery, showBookmarksOnly) {
        allGames.filter { game ->
            val matchesSearch =
                searchQuery.isBlank() || game.title.contains(searchQuery, ignoreCase = true)
            val matchesBookmark = !showBookmarksOnly || isBookmarked(game.id)
            matchesSearch && matchesBookmark
        }
    }

    val bg = MaterialTheme.colorScheme.background

    Scaffold(
        containerColor = bg,
        topBar = {
            StoreTopBarWithBack(
                onBack = onBack,
                isSearching = isSearching,
                searchQuery = searchQuery,
                onSearchQueryChange = { searchQuery = it },
                onSearchToggle = {
                    isSearching = !isSearching
                    if (!isSearching) searchQuery = ""
                },
                showBookmarksOnly = showBookmarksOnly,
                onToggleBookmarkFilter = { showBookmarksOnly = !showBookmarksOnly }
            )
        },
        bottomBar = { StoreBottomBar(onToggleDarkMode, onOpenSettings) }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            items(games) { game ->
                StoreGameRow(
                    game = game,
                    price = "Install",
                    ageRating = "3+",
                    isBookmarked = isBookmarked(game.id),
                    onToggleBookmark = { onToggleBookmark(game.id) },
                    onClick = { onGameClick(game.id) }
                )
                Divider(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    thickness = 0.5.dp,
                    modifier = Modifier.padding(start = 88.dp)
                )
            }
        }
    }
}

/* ---------- TOP BAR WITH ANIMATED SEARCH + BOOKMARK FILTER ---------- */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun StoreTopBarWithBack(
    onBack: () -> Unit,
    isSearching: Boolean,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    onSearchToggle: () -> Unit,
    showBookmarksOnly: Boolean,
    onToggleBookmarkFilter: () -> Unit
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
        navigationIcon = {
            IconButton(onClick = {
                if (isSearching) {
                    onSearchToggle()
                } else {
                    onBack()
                }
            }) {
                Icon(
                    imageVector = Icons.Filled.ArrowBack,
                    contentDescription = "Back"
                )
            }
        },
        title = {
            AnimatedContent(
                targetState = isSearching,
                label = "listTopBarSearch"
            ) { searching ->
                if (searching) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = onSearchQueryChange,
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(999.dp)),
                        placeholder = { Text("Search games") },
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
        actions = {
            // Bookmark filter icon
            IconButton(onClick = onToggleBookmarkFilter) {
                Icon(
                    imageVector = if (showBookmarksOnly)
                        Icons.Filled.Bookmark
                    else
                        Icons.Outlined.BookmarkBorder,
                    contentDescription = "Filter favorites"
                )
            }

            // Search icon
            IconButton(onClick = onSearchToggle) {
                Icon(
                    imageVector = Icons.Filled.Search,
                    contentDescription = "Search"
                )
            }
        }
    )
}

/* ---------- BOTTOM BAR (unchanged) ---------- */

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

/* ---------- ROW WITH PER-GAME BOOKMARK ---------- */

@Composable
private fun StoreGameRow(
    game: Game,
    price: String,
    ageRating: String,              // still here but not used visually
    isBookmarked: Boolean,
    onToggleBookmark: () -> Unit,
    onClick: () -> Unit
) {
    val bg = MaterialTheme.colorScheme.background
    val surface = MaterialTheme.colorScheme.surface
    val onBg = MaterialTheme.colorScheme.onBackground

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(bg)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Game image
        Image(
            painter = rememberAsyncImagePainter(game.posterUrl),
            contentDescription = null,
            modifier = Modifier
                .size(56.dp)
                .clip(RoundedCornerShape(18.dp)),
            contentScale = ContentScale.Crop
        )

        Spacer(Modifier.width(12.dp))

        // Title + meta text
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = game.title,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.SemiBold,
                color = onBg
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = "${"%.1f".format(game.rating)} • ${game.genre.title}",
                style = MaterialTheme.typography.bodySmall,
                color = onBg.copy(alpha = 0.7f)
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = "In-app purchases",
                style = MaterialTheme.typography.labelSmall,
                color = onBg.copy(alpha = 0.6f)
            )
        }

        Spacer(Modifier.width(12.dp))

        // RIGHT SIDE: bookmark + Install on ONE LINE
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onToggleBookmark) {
                Icon(
                    imageVector = if (isBookmarked)
                        Icons.Filled.Bookmark
                    else
                        Icons.Outlined.BookmarkBorder,
                    contentDescription = if (isBookmarked)
                        "Remove from favorites"
                    else
                        "Add to favorites"
                )
            }

            Spacer(Modifier.width(8.dp))

            Surface(
                shape = RoundedCornerShape(999.dp),
                color = surface
            ) {
                Text(
                    text = price,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
                    style = MaterialTheme.typography.labelMedium,
                    color = Color(0xFF00C853),          // a nice green like real stores
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

