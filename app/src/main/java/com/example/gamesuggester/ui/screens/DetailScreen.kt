package com.example.gamesuggester.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.PlayCircle
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.app.ShareCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import com.example.gamesuggester.data.FakeRepo
import com.example.gamesuggester.ui.NavVm
import com.example.gamesuggester.ui.components.RatingBar
import com.example.gamesuggester.ui.util.posterUrlOrAuto
import coil.request.ImageRequest
import androidx.compose.ui.platform.LocalContext
import com.example.gamesuggester.ui.util.rememberAutoPosterUrl
import androidx.compose.runtime.getValue
// imports you need at the top of DetailScreen.kt
import android.app.Activity
import android.content.ActivityNotFoundException
import java.net.URLEncoder

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    gameId: String,
    onBack: () -> Unit
) {
    // ✅ get the VM *inside* the composable (not as a default param)
    val vm: NavVm = viewModel()

    val game = remember(gameId) { FakeRepo.getGame(gameId) }
    val ctx = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(game?.title ?: "Game") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    if (game != null) {
                        val fav = vm.isFavorite(game.id)
                        IconButton(onClick = { vm.toggleFavorite(game.id) }) {
                            if (fav) Icon(Icons.Filled.Favorite, contentDescription = "Unfavorite")
                            else Icon(Icons.Outlined.FavoriteBorder, contentDescription = "Favorite")
                        }
                        IconButton(onClick = {
                            ShareCompat.IntentBuilder(ctx)
                                .setType("text/plain")
                                .setText("${game.title} — ${game.youtubeUrl}")
                                .startChooser()
                        }) {
                            Icon(Icons.Outlined.Share, contentDescription = "Share")
                        }
                    }
                }
            )
        }
    ) { p ->
        if (game == null) {
            Box(
                Modifier
                    .fillMaxSize()
                    .padding(p),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) { Text("Not found") }
            return@Scaffold
        }

        Column(Modifier.fillMaxSize().padding(p)) {
            Card(
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth()
                    .height(240.dp),
            ) {
                val poster by rememberAutoPosterUrl(game)

                Image(
                    painter = rememberAsyncImagePainter(
                        ImageRequest.Builder(LocalContext.current)
                            .data(poster)
                            .crossfade(true)
                            .build()
                    ),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )



            }

            Column(Modifier.padding(horizontal = 16.dp)) {
                Text(game.title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(6.dp))
                RatingBar(game.rating)
                Spacer(Modifier.height(10.dp))
                Text(game.about, style = MaterialTheme.typography.bodyLarge)
                Spacer(Modifier.height(16.dp))
                Button(
                    onClick = {

                        val primaryUrl = game.youtubeUrl.ifBlank {
                            // build a search url if your repo has an empty/malformed link
                            "https://www.youtube.com/results?search_query=" +
                                    URLEncoder.encode("${game.title} gameplay", "UTF-8")
                        }

                        // Primary VIEW intent (works for YouTube app or any browser)
                        val base = Intent(Intent.ACTION_VIEW, Uri.parse(primaryUrl))
                            .addCategory(Intent.CATEGORY_BROWSABLE)

                        // If we're not in an Activity, we must add NEW_TASK
                        val chooser = Intent.createChooser(base, "Open with").apply {
                            if (ctx !is Activity) addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                        }

                        try {
                            ctx.startActivity(chooser)
                        } catch (e: ActivityNotFoundException) {
                            // Final fallback: open a generic search in any browser
                            val fallback = Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse(
                                    "https://www.youtube.com/results?search_query=" +
                                            URLEncoder.encode("${game.title} gameplay", "UTF-8")
                                )
                            ).addCategory(Intent.CATEGORY_BROWSABLE).apply {
                                if (ctx !is Activity) addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                            }
                            ctx.startActivity(fallback)
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Outlined.PlayCircle, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Watch gameplay on YouTube")
                }

                Spacer(Modifier.height(16.dp))

                // screenshots (if provided in your data)
                val shots = game.screenshots
                if (shots.isNotEmpty()) {
                    Text("Screenshots", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(8.dp))
                    LazyRow(contentPadding = PaddingValues(horizontal = 4.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(shots) { url ->
                            Card(shape = RoundedCornerShape(16.dp), modifier = Modifier.size(width = 240.dp, height = 140.dp)) {
                                Image(
                                    painter = rememberAsyncImagePainter(url),
                                    contentDescription = null,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                        }
                    }
                }

                Spacer(Modifier.height(24.dp))
            }
        }
    }
}
