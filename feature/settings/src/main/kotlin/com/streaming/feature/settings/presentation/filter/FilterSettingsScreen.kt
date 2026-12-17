package com.streaming.feature.settings.presentation.filter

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
fun FilterSettingsScreen(onBack: () -> Unit = {}) {
    Scaffold(topBar = { TopAppBar(title = { Text("Filter Settings") }) }) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(Spacing.lg),
            verticalArrangement = Arrangement.spacedBy(Spacing.lg)
        ) {

            var sort by remember { mutableStateOf("Popularity") }
            var quality by remember { mutableStateOf("4K") }
            var year by remember { mutableStateOf("2026") }
            SettingsBanner(title = "Advanced Filters", subtitle = "Year, country, rating, provider, quality and sorting", icon = Icons.Filled.Tune)
            SettingsSection("Quality & Year") {
                SettingsChoiceRow(title = "Quality", options = listOf("4K", "1080p", "720p", "SD"), selected = quality, onSelect = { quality = it })
                SettingsChoiceRow(title = "Year", options = listOf("Any", "2026", "2025", "2024", "2020-2023"), selected = year, onSelect = { year = it })
            }
            SettingsSection("Sorting") {
                SettingsChoiceRow(title = "Sort by", options = listOf("Popularity", "Newest", "Rating", "A-Z"), selected = sort, onSelect = { sort = it })
            }
            SettingsSection("Advanced") {
                SettingsActionRow(title = "Country", value = "All")
                SettingsActionRow(title = "Rating", value = "All")
                SettingsActionRow(title = "Provider", value = "All")
                SettingsActionRow(title = "Save preset", value = "Save", onClick = {})
            }
            TextButton(onClick = onBack) { Text("Back") }
        }
    }
}
