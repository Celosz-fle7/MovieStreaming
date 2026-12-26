package com.streaming.feature.settings.presentation.provider

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import com.streaming.core.designsystem.theme.BackgroundDark
import com.streaming.core.designsystem.theme.PrimaryDark
import com.streaming.core.designsystem.theme.Spacing
import com.streaming.core.network.newtv.NewTvSession
import com.streaming.feature.settings.presentation.components.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProviderSettingsScreen(onBack: () -> Unit = {}) {
    val context = LocalContext.current
    LaunchedEffect(Unit) { NewTvSession.init(context) }
    var activeProviderId by remember { mutableStateOf(NewTvSession.ott) }

    val providers = listOf(
        Triple("nf", "Netflix", "Katalog film & serial Netflix via NewTV"),
        Triple("pv", "Prime Video", "Katalog Amazon Prime Video via NewTV"),
        Triple("hs", "Disney+ Hotstar", "Katalog Disney, Marvel, Pixar & Serial")
    )

    Scaffold(
        containerColor = BackgroundDark,
        topBar = {
            TopAppBar(
                title = { Text("Provider & Katalog", color = Color.White, fontWeight = FontWeight.Bold) },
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
                title = "Provider Aktif",
                subtitle = "Pilih katalog utama yang digunakan di Home, Discover & Search",
                icon = Icons.Filled.Cloud
            )
            SettingsSection("Daftar Provider") {
                providers.forEach { (id, name, desc) ->
                    val isSelected = activeProviderId == id
                    val isCached = NewTvSession.getCachedFeed(id, NewTvSession.TAB_ALL) != null
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                activeProviderId = id
                                NewTvSession.ott = id
                                Toast.makeText(context, "Provider diubah ke $name", Toast.LENGTH_SHORT).show()
                            }
                            .padding(Spacing.sm),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
                    ) {
                        RadioButton(
                            selected = isSelected,
                            onClick = {
                                activeProviderId = id
                                NewTvSession.ott = id
                                Toast.makeText(context, "Provider diubah ke $name", Toast.LENGTH_SHORT).show()
                            },
                            colors = RadioButtonDefaults.colors(selectedColor = PrimaryDark)
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(name, style = MaterialTheme.typography.bodyLarge, color = Color.White)
                            Text(desc, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text(
                                text = if (isCached) "Cache tersedia" else "Siap dimuat saat dibuka",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isCached) PrimaryDark else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
            SettingsSection("Status Sesi") {
                SettingsActionRow(
                    title = "Token NewTV",
                    value = if (NewTvSession.hasToken()) "Aktif" else "Belum aktif",
                    onClick = {
                        val status = if (NewTvSession.hasToken()) "Sesi provider aktif" else "Buka Home untuk mengaktifkan sesi"
                        Toast.makeText(context, status, Toast.LENGTH_SHORT).show()
                    }
                )
            }
        }
    }
}
