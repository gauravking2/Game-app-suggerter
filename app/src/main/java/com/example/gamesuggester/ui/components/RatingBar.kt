
package com.example.gamesuggester.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

@Composable

fun RatingBar(rating: Double, max: Int = 5) {
    val filled = rating.roundToInt().coerceIn(0, max)
    Row {
        repeat(max) { i ->
            val icon = if (i < filled) Icons.Filled.Star else Icons.Outlined.Star
            Icon(icon, contentDescription = null, modifier = Modifier.size(18.dp))
        }
    }
}
