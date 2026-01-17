package com.example.gamesuggester.ui.util

import com.example.gamesuggester.model.Game
import java.net.URLEncoder

private fun isPlaceholder(url: String?): Boolean {
    if (url.isNullOrBlank()) return true
    val u = url.lowercase()
    return "placehold.co" in u || "placeholder" in u
}

/**
 * Returns a usable poster URL:
 * - Uses game.posterUrl when it's not a placeholder/empty
 * - Otherwise returns a deterministic Picsum image seeded by the game title.
 *
 * Picsum is very reliable on emulators and devices and doesn't require any API key.
 */
fun posterUrlOrAuto(game: Game): String {
    val current = game.posterUrl
    if (!isPlaceholder(current)) return current

    // Seed the image with the game title to keep it consistent between runs
    val seed = URLEncoder.encode(game.title.lowercase(), "UTF-8")
    // Portrait-ish size that looks good in the list and detail header
    return "https://picsum.photos/seed/$seed/600/900"
}
