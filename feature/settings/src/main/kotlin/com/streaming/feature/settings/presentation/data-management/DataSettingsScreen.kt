package com.streaming.feature.settings.presentation.datamanagement

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.theme.BackgroundDark
import com.streaming.core.designsystem.theme.OutlineDark
import com.streaming.core.designsystem.theme.PrimaryDark
import com.streaming.core.designsystem.theme.Spacing
import com.streaming.core.designsystem.theme.SurfaceDark
import com.streaming.core.network.newtv.UserLibraryStore
import com.streaming.feature.settings.presentation.components.*
import java.io.File
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DataSettingsScreen(onBack: () -> Unit = {}) {
    val context = LocalContext.current
    LaunchedEffect(Unit) { UserLibraryStore.init(context) }
    val historyItems by UserLibraryStore.history.collectAsState()
    var cacheBytes by remember { mutableStateOf(computeDirSizeBytes(context.cacheDir)) }
    var showClearCacheDialog by remember { mutableStateOf(false) }
    var showClearHistoryDialog by remember { mutableStateOf(false) }
    val historyClearedLabel = if (historyItems.isEmpty()) "Kosong" else "${historyItems.size} item"

    val cacheLimitBytes = 512L * 1024L * 1024L
    val cacheProgress = (cacheBytes.toFloat() / cacheLimitBytes.toFloat()).coerceIn(0f, 1f)

    Scaffold(
        containerColor = BackgroundDark,
        topBar = {
            TopAppBar(
                title = { Text("Data & Penyimpanan", color = Color.White, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Kembali", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BackgroundDark)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(Spacing.lg),
            verticalArrangement = Arrangement.spacedBy(Spacing.lg)
        ) {
            SettingsBanner(
                title = "Manajemen Data",
                subtitle = "Penyimpanan cache, unduhan, hemat kuota & sinkronisasi",
                icon = Icons.Filled.Storage
            )
            SettingsSection("Ringkasan Cache") {
                Column(
                    modifier = Modifier.padding(Spacing.sm),
                    verticalArrangement = Arrangement.spacedBy(Spacing.sm)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Cache digunakan", color = Color.White)
                        Text(
                            text = "${formatBytes(cacheBytes)} / 512 MB",
                            color = PrimaryDark,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    LinearProgressIndicator(
                        progress = cacheProgress,
                        color = PrimaryDark,
                        trackColor = OutlineDark,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(50))
                    )
                    Text(
                        text = "Menghapus cache tidak akan menghapus akun atau pengaturan.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            SettingsSection("Unduhan & Sinkronisasi") {
                var wifiOnlyDownloads by remember { mutableStateOf(true) }
                SettingsToggleRow(
                    title = "Unduh Hanya via Wi-Fi",
                    description = "Hindari pemakaian kuota seluler",
                    checked = wifiOnlyDownloads,
                    onCheckedChange = { wifiOnlyDownloads = it }
                )
                var autoSync by remember { mutableStateOf(true) }
                SettingsToggleRow(
                    title = "Sinkronisasi Otomatis",
                    description = "Sinkronkan progres tonton antar perangkat",
                    checked = autoSync,
                    onCheckedChange = { autoSync = it }
                )
                var dataSaverMode by remember { mutableStateOf(false) }
                SettingsToggleRow(
                    title = "Mode Hemat Kuota",
                    description = "Turunkan kualitas streaming saat memakai data seluler",
                    checked = dataSaverMode,
                    onCheckedChange = { dataSaverMode = it }
                )
            }
            SettingsSection("Perawatan") {
                SettingsActionRow(
                    title = "Bersihkan Cache",
                    value = formatBytes(cacheBytes),
                    onClick = { showClearCacheDialog = true }
                )
                SettingsActionRow(
                    title = "Bersihkan Riwayat",
                    value = historyClearedLabel,
                    onClick = { showClearHistoryDialog = true }
                )
            }
        }
    }

    if (showClearCacheDialog) {
        AlertDialog(
            onDismissRequest = { showClearCacheDialog = false },
            containerColor = SurfaceDark,
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.border(1.dp, OutlineDark, RoundedCornerShape(20.dp)),
            title = { Text("Bersihkan Cache?", color = Color.White, fontWeight = FontWeight.Bold) },
            text = {
                Text(
                    "Ukuran cache saat ini ${formatBytes(cacheBytes)}. Poster dan buffer sementara akan dihapus.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        clearDirectory(context.cacheDir)
                        context.externalCacheDir?.let { clearDirectory(it) }
                        cacheBytes = computeDirSizeBytes(context.cacheDir)
                        showClearCacheDialog = false
                        Toast.makeText(context, "Cache berhasil dibersihkan", Toast.LENGTH_SHORT).show()
                    },
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryDark)
                ) {
                    Text("Bersihkan", color = Color.White)
                }
            },
            dismissButton = {
                TextButton(onClick = { showClearCacheDialog = false }) {
                    Text("Batal", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        )
    }

    if (showClearHistoryDialog) {
        AlertDialog(
            onDismissRequest = { showClearHistoryDialog = false },
            containerColor = SurfaceDark,
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.border(1.dp, OutlineDark, RoundedCornerShape(20.dp)),
            title = { Text("Bersihkan Riwayat?", color = Color.White, fontWeight = FontWeight.Bold) },
            text = {
                Text(
                    "Daftar riwayat lokal di perangkat ini akan direset.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        UserLibraryStore.clearHistory()
                        showClearHistoryDialog = false
                        Toast.makeText(context, "Riwayat lokal dibersihkan", Toast.LENGTH_SHORT).show()
                    },
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryDark)
                ) {
                    Text("Hapus", color = Color.White)
                }
            },
            dismissButton = {
                TextButton(onClick = { showClearHistoryDialog = false }) {
                    Text("Batal", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        )
    }
}

private fun computeDirSizeBytes(dir: File?): Long {
    if (dir == null || !dir.exists()) return 0L
    var total = 0L
    dir.listFiles()?.forEach { child ->
        total += if (child.isDirectory) computeDirSizeBytes(child) else child.length()
    }
    return total
}

private fun clearDirectory(dir: File?) {
    if (dir == null || !dir.exists()) return
    dir.listFiles()?.forEach { child ->
        child.deleteRecursively()
    }
}

private fun formatBytes(bytes: Long): String {
    if (bytes <= 0L) return "0 KB"
    val kb = bytes / 1024.0
    if (kb < 1024.0) return String.format(Locale.US, "%.0f KB", kb)
    val mb = kb / 1024.0
    return String.format(Locale.US, "%.1f MB", mb)
}
