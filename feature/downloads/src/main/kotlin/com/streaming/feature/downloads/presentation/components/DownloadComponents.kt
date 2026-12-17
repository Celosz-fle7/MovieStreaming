package com.streaming.feature.downloads.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DownloadCard(title: String, progress: Int, onPause: () -> Unit = {}) {
    Card(modifier = Modifier.fillMaxWidth().padding(4.dp)) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(title)
            LinearProgressIndicator(progress = progress / 100f, modifier = Modifier.fillMaxWidth())
            TextButton(onClick = onPause) { Text("Pause") }
        }
    }
}

@Composable
fun DownloadProgress(progress: Int) {
    LinearProgressIndicator(progress = progress / 100f, modifier = Modifier.fillMaxWidth())
}

@Composable
fun DownloadQueue(count: Int) { Text("Queued: $count") }

@Composable
fun StorageIndicator(usedMb: Long, totalMb: Long = 64_000L) {
    Text("Storage: $usedMb MB / $totalMb MB")
}
