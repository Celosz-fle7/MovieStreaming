package com.streaming.feature.settings.presentation.genre

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.theme.Spacing
import com.streaming.feature.settings.presentation.components.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GenreSettingsScreen(onBack: () -> Unit = {}) {
    Scaffold(topBar = { TopAppBar(title = { Text("Genre Settings") }) }) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(Spacing.lg),
            verticalArrangement = Arrangement.spacedBy(Spacing.lg)
        ) {

            var favorites by remember { mutableStateOf(setOf("Action", "Drama")) }
            val genres = listOf("Action", "Drama", "Comedy", "Horror", "Sci-Fi", "Romance", "Mystery", "Adventure")
            SettingsBanner(title = "Genre & Categories", subtitle = "Favorite genres, categories and subcategories", icon = Icons.Filled.Category)
            SettingsSection("Favorite Genres") {
                Column(modifier = Modifier.padding(Spacing.sm), verticalArrangement = Arrangement.spacedBy(Spacing.xs)) {
                    genres.chunked(3).forEach { row ->
                        Row(horizontalArrangement = Arrangement.spacedBy(Spacing.xs)) {
                            row.forEach { genre ->
                                FilterChip(
                                    selected = genre in favorites,
                                    onClick = { favorites = if (genre in favorites) favorites - genre else favorites + genre },
                                    label = { Text(genre) }
                                )
                            }
                        }
                    }
                }
            }
            SettingsSection("Categories") {
                SettingsActionRow(title = "Movies", value = "Enabled")
                SettingsActionRow(title = "Series", value = "Enabled")
                SettingsActionRow(title = "Live TV", value = "Enabled")
            }
            TextButton(onClick = onBack) { Text("Back") }
        }
    }
}
