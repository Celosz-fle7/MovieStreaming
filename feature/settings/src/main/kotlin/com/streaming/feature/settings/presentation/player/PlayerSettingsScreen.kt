package com.streaming.feature.settings.presentation.player

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.theme.Spacing


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlayerSettingsScreen(onBack: () -> Unit = {}) {
    val options = listOf("Auto Play", "Skip Intro", "Next Episode", "Picture in Picture", "Data Saver")
    var toggles by remember { mutableStateOf(options.associate { it to true }) }
    Scaffold(topBar = { TopAppBar(title = { Text("Player Settings") }) }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(Spacing.lg),
            verticalArrangement = Arrangement.spacedBy(Spacing.sm)
        ) {
            options.forEach { option ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = Spacing.xs),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = option, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
                    Switch(
                        checked = toggles[option] ?: true,
                        onCheckedChange = { toggles = toggles + (option to it) }
                    )
                }
                HorizontalDivider()
            }
            TextButton(onClick = onBack) { Text("Back") }
        }
    }
}
