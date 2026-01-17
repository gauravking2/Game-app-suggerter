package com.example.gamesuggester.ui.util

import androidx.compose.runtime.*
import com.example.gamesuggester.model.Game
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject
import java.net.URLEncoder

private fun isPlaceholder(url: String?): Boolean {
    if (url.isNullOrBlank()) return true
    val u = url.lowercase()
    return "placehold.co" in u || "placeholder" in u
}

private fun picsumFallback(title: String): String {
    val seed = URLEncoder.encode(title.lowercase(), "UTF-8")
    return "https://picsum.photos/seed/$seed/600/900"
}

/**
 * Resolves a good poster URL for a game:
 * - If game.posterUrl is non-empty and not a placeholder -> use it.
 * - Else try Wikipedia Summary API to get the page thumbnail.
 * - Else fall back to a consistent Picsum image.
 *
 * Returns a State<String> you can pass directly into Coil.
 */
@Composable
fun rememberAutoPosterUrl(game: Game): State<String> {
    val fallback = remember(game.id) { picsumFallback(game.title) }
    val (url, setUrl) = remember(game.id) { mutableStateOf(fallback) }

    LaunchedEffect(game.id) {
        // Use explicit link if provided
        val explicit = game.posterUrl
        if (!isPlaceholder(explicit)) {
            setUrl(explicit)
            return@LaunchedEffect
        }

        // Otherwise query Wikipedia Summary API for the thumbnail
        val encoded = URLEncoder.encode(game.title, "UTF-8")
        val api = "https://en.wikipedia.org/api/rest_v1/page/summary/$encoded"

        val client = OkHttpClient()
        val request = Request.Builder().url(api).build()

        val resolved = withContext(Dispatchers.IO) {
            try {
                client.newCall(request).execute().use { resp ->
                    if (!resp.isSuccessful) return@use null
                    val body = resp.body?.string() ?: return@use null
                    val json = JSONObject(body)
                    json.optJSONObject("thumbnail")?.optString("source")
                }
            } catch (_: Exception) { null }
        }

        setUrl(resolved ?: fallback)
    }

    return rememberUpdatedState(url)
}
