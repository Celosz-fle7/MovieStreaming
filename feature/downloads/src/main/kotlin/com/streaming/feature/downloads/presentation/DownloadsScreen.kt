package com.streaming.feature.downloads.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.theme.Spacing

@Composable
fun DownloadsScreen(onBack: () -> Unit = {}) {
    val viewModel = remember { DownloadViewModel() }
    val state by viewModel.state.collectAsState()
    Column(modifier = Modifier.fillMaxSize().padding(Spacing.lg)) {
        Text(text = "Downloads", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(Spacing.sm))
        Text(text = "Storage used: ${state.storageUsedMb} MB", style = MaterialTheme.typography.bodyMedium)
        Spacer(modifier = Modifier.height(Spacing.lg))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
            items(state.items, key = { it.id }) { item ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(Spacing.md)) {
                        Text(text = item.title, style = MaterialTheme.typography.titleMedium)
                        Text(text = "${item.state} · ${item.progress}%", style = MaterialTheme.typography.bodyMedium)
                        LinearProgressIndicator(progress = item.progress / 100f, modifier = Modifier.fillMaxWidth().padding(top = Spacing.sm))
                        Row(horizontalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                            TextButton(onClick = { viewModel.dispatch(DownloadIntent.Pause(item.id)) }) { Text("Pause") }
                            TextButton(onClick = { viewModel.dispatch(DownloadIntent.Delete(item.id)) }) { Text("Delete") }
                        }
                    }
                }
            }
        }
        TextButton(onClick = onBack) { Text("Back") }
    }
}
