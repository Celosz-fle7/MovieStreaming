package com.streaming.feature.settings.presentation.appearance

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
fun AppearanceScreen(onBack: () -> Unit = {}) {
    Scaffold(topBar = { TopAppBar(title = { Text("Appearance") }) }) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(Spacing.lg),
            verticalArrangement = Arrangement.spacedBy(Spacing.lg)
        ) {

            SettingsBanner(title = "Appearance", subtitle = "Theme, language, poster layout and animation", icon = Icons.Filled.Palette)
            SettingsSection("Theme & Color") {
            var theme_mode by remember { mutableStateOf("Dark") }
            SettingsChoiceRow(title = "Theme Mode", options = listOf("Dark", "Light", "System"), selected = theme_mode, onSelect = { theme_mode = it })
            var color_accent by remember { mutableStateOf("Red") }
            SettingsChoiceRow(title = "Color Accent", options = listOf("Red", "Blue", "Green", "Purple"), selected = color_accent, onSelect = { color_accent = it })
            }
            SettingsSection("Display") {
            var language by remember { mutableStateOf("Bahasa Indonesia") }
            SettingsChoiceRow(title = "Language", options = listOf("Bahasa Indonesia", "English"), selected = language, onSelect = { language = it })
            var font_size by remember { mutableStateOf("Medium") }
            SettingsChoiceRow(title = "Font Size", options = listOf("Small", "Medium", "Large"), selected = font_size, onSelect = { font_size = it })
            var poster_layout by remember { mutableStateOf("Portrait") }
            SettingsChoiceRow(title = "Poster Layout", options = listOf("Portrait", "Landscape"), selected = poster_layout, onSelect = { poster_layout = it })
            var grid_density by remember { mutableStateOf("Comfortable") }
            SettingsChoiceRow(title = "Grid Density", options = listOf("Compact", "Comfortable", "Spacious"), selected = grid_density, onSelect = { grid_density = it })
            }
            SettingsSection("Motion") {
            var animations by remember { mutableStateOf(true) }
            SettingsToggleRow(title = "Animations", description = "Enable UI transitions", checked = animations, onCheckedChange = { animations = it })
            var tv_focus_highlight by remember { mutableStateOf(true) }
            SettingsToggleRow(title = "TV Focus Highlight", description = "Highlight focused item on TV", checked = tv_focus_highlight, onCheckedChange = { tv_focus_highlight = it })
            }
            TextButton(onClick = onBack) { Text("Back") }
        }
    }
}
