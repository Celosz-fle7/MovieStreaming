package com.streaming.feature.updatecenter.presentation

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.theme.Spacing

@Composable
fun UpdateCheckPopup() {
    val context = LocalContext.current
    val viewModel = remember { UpdateViewModel() }
    val state by viewModel.state.collectAsState()
    var dismissedVersion by remember { mutableStateOf(-1) }

    LaunchedEffect(Unit) {
        val version = currentAppVersion(context)
        viewModel.checkUpdate(version.versionCode, version.versionName)
    }

    LaunchedEffect(viewModel) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is UpdateEffect.OpenUrl -> {
                    try {
                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(effect.url)))
                    } catch (t: Throwable) {
                        Toast.makeText(context, "Tidak dapat membuka tautan pembaruan", Toast.LENGTH_SHORT).show()
                    }
                }
                is UpdateEffect.ShowMessage ->
                    Toast.makeText(context, effect.message, Toast.LENGTH_SHORT).show()
            }
        }
    }

    val latest = state.latest
    if (state.updateAvailable && latest != null && dismissedVersion != latest.versionCode) {
        AlertDialog(
            onDismissRequest = {
                if (!latest.mandatory) dismissedVersion = latest.versionCode
            },
            title = { Text("Pembaruan Tersedia") },
            text = {
                Column(
                    modifier = Modifier.padding(top = Spacing.xs),
                    verticalArrangement = Arrangement.spacedBy(Spacing.sm)
                ) {
                    Text(
                        text = "Versi ${latest.versionName} tersedia. Versi terpasang: ${state.currentVersionName}.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    if (latest.releaseNotes.isNotEmpty()) {
                        Text(text = "Yang baru:", style = MaterialTheme.typography.titleSmall)
                        latest.releaseNotes.forEach { note ->
                            Text(
                                text = "\u2022 $note",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = { viewModel.startUpdate(context) },
                    enabled = !state.downloading
                ) {
                    Text(
                        if (state.downloading) "Mengunduh ${state.progress}%"
                        else "Update Sekarang"
                    )
                }
            },
            dismissButton = {
                if (!latest.mandatory) {
                    TextButton(onClick = { dismissedVersion = latest.versionCode }) {
                        Text("Nanti")
                    }
                }
            }
        )
    }
}
