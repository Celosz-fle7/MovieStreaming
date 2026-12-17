package com.streaming.feature.settings.presentation.catalog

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
fun CatalogSettingsScreen(onBack: () -> Unit = {}) {
    Scaffold(topBar = { TopAppBar(title = { Text("Catalog Settings") }) }) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(Spacing.lg),
            verticalArrangement = Arrangement.spacedBy(Spacing.lg)
        ) {

            SettingsBanner(title = "Catalog", subtitle = "Movies, series, episodes and metadata sync", icon = Icons.Filled.Movie)
            SettingsSection("Content Types") {
            var show_movies by remember { mutableStateOf(true) }
            SettingsToggleRow(title = "Show Movies", description = "Include movies in catalog", checked = show_movies, onCheckedChange = { show_movies = it })
            var show_series by remember { mutableStateOf(true) }
            SettingsToggleRow(title = "Show Series", description = "Include series in catalog", checked = show_series, onCheckedChange = { show_series = it })
            var show_episodes by remember { mutableStateOf(true) }
            SettingsToggleRow(title = "Show Episodes", description = "Show episode lists on detail", checked = show_episodes, onCheckedChange = { show_episodes = it })
            }
            SettingsSection("Catalog Sync") {
            var auto_update_catalog by remember { mutableStateOf(true) }
            SettingsToggleRow(title = "Auto Update Catalog", description = "Update catalog without new APK", checked = auto_update_catalog, onCheckedChange = { auto_update_catalog = it })
            var include_unavailable by remember { mutableStateOf(false) }
            SettingsToggleRow(title = "Include Unavailable", description = "Show unavailable titles", checked = include_unavailable, onCheckedChange = { include_unavailable = it })
                SettingsActionRow(title = "Catalog metadata", value = "Sync now")
            }
            TextButton(onClick = onBack) { Text("Back") }
        }
    }
}
