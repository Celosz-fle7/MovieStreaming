package com.streaming.feature.settings.presentation.datamanagement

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
fun DataSettingsScreen(onBack: () -> Unit = {}) {
    Scaffold(topBar = { TopAppBar(title = { Text("Data Settings") }) }) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(Spacing.lg),
            verticalArrangement = Arrangement.spacedBy(Spacing.lg)
        ) {

            SettingsBanner(title = "Data Management", subtitle = "Storage, downloads, data usage and sync", icon = Icons.Filled.Storage)
            SettingsSection("Storage Overview") {
                Column(modifier = Modifier.padding(Spacing.sm), verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Used storage")
                        Text("128 MB / 512 MB cache limit")
                    }
                    LinearProgressIndicator(progress = 0.25f, modifier = Modifier.fillMaxWidth())
                    Text("Downloads: 3 items · 640 MB", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            SettingsSection("Downloads & Sync") {
            var wi-fi_only_downloads by remember { mutableStateOf(true) }
            SettingsToggleRow(title = "Wi-Fi Only Downloads", description = "Avoid mobile data usage", checked = wi-fi_only_downloads, onCheckedChange = { wi-fi_only_downloads = it })
            var auto_sync by remember { mutableStateOf(true) }
            SettingsToggleRow(title = "Auto Sync", description = "Sync progress across devices", checked = auto_sync, onCheckedChange = { auto_sync = it })
            var data_saver_mode by remember { mutableStateOf(false) }
            SettingsToggleRow(title = "Data Saver Mode", description = "Reduce streaming quality", checked = data_saver_mode, onCheckedChange = { data_saver_mode = it })
            }
            SettingsSection("Maintenance") {
                SettingsActionRow(title = "Clear cache", value = "Clear", onClick = {})
                SettingsActionRow(title = "Clear history", value = "Clear", onClick = {})
            }
            TextButton(onClick = onBack) { Text("Back") }
        }
    }
}
