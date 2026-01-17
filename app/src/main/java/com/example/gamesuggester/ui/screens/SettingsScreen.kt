package com.example.gamesuggester.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun SettingsScreen(
    onToggleDarkMode: () -> Unit,
    onBackToStore: () -> Unit
) {
    val bg = MaterialTheme.colorScheme.background

    Scaffold(
        containerColor = bg,
        topBar = { SettingsTopBar() },
        bottomBar = { SettingsBottomBar(onToggleDarkMode, onBackToStore) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            AutoUpdateCard()

            Spacer(Modifier.height(16.dp))

            Text(
                text = "ABOUT",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
            )

            Spacer(Modifier.height(8.dp))

            AboutCard()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SettingsTopBar() {
    TopAppBar(
        title = {
            Text(
                text = "STORE",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.ExtraBold
                )
            )
        }
    )
}

@Composable
private fun SettingsBottomBar(
    onToggleDarkMode: () -> Unit,
    onBackToStore: () -> Unit
) {
    val unselected = Color(0xFF8A8A8A)

    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        NavigationBarItem(
            selected = false,
            onClick = onBackToStore,
            icon = { Icon(Icons.Outlined.Home, contentDescription = "Store") },
            label = { Text("Store") },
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
            onClick = onToggleDarkMode,
            icon = { Icon(Icons.Outlined.DarkMode, contentDescription = "Dark Mode") },
            label = { Text("Dark Mode") }
        )

        NavigationBarItem(
            selected = true,
            onClick = { },
            icon = { Icon(Icons.Outlined.Settings, contentDescription = "Settings") },
            label = { Text("Settings") },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = Color(0xFFCDC2FF),
                selectedIconColor = Color.White,
                selectedTextColor = Color.White,
                unselectedIconColor = unselected,
                unselectedTextColor = unselected
            )
        )
    }
}

@Composable
private fun AutoUpdateCard() {
    var enabled by remember { mutableStateOf(true) }

    Surface(
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(24.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Auto update",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Allow automatic updates for app and games",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = "Last checked: Dec 9, 2025, 11:18 AM",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                )
            }

            Switch(
                checked = enabled,
                onCheckedChange = { enabled = it }
            )
        }
    }
}

@Composable
private fun AboutCard() {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(24.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            SettingsRow(title = "Support", subtitle = null)
            Divider()
            SettingsRow(title = "App Version", subtitle = "0.10.0")
            Divider()
            SettingsRow(title = "Privacy Policy")
            Divider()
            SettingsRow(
                title = "Open source licenses",
                subtitle = "License detail for open source software"
            )
            Divider()
            SettingsRow(
                title = "Legal",
                subtitle = "End User License Agreement"
            )
        }
    }
}

@Composable
private fun SettingsRow(
    title: String,
    subtitle: String? = null
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Medium
        )
        if (subtitle != null) {
            Spacer(Modifier.height(2.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
            )
        }
    }
}
