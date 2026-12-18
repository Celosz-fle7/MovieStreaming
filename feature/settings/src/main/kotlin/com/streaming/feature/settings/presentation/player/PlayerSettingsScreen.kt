package com.streaming.feature.settings.presentation.player

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import com.streaming.core.designsystem.theme.BackgroundDark
import com.streaming.core.designsystem.theme.Spacing
import com.streaming.core.network.newtv.AppSettingsStore
import com.streaming.feature.settings.presentation.components.SettingsBanner
import com.streaming.feature.settings.presentation.components.SettingsChoiceRow
import com.streaming.feature.settings.presentation.components.SettingsSection
import com.streaming.feature.settings.presentation.components.SettingsToggleRow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlayerSettingsScreen(onBack: () -> Unit = {}) {
    val context = LocalContext.current
    LaunchedEffect(Unit) {
        AppSettingsStore.init(context)
    }
    val settings by AppSettingsStore.settings.collectAsState()

    Scaffold(
        containerColor = BackgroundDark,
        topBar = {
            TopAppBar(
                title = { Text("Pemutar Video", color = Color.White, fontWeight = FontWeight.Bold) },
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
                .background(BackgroundDark)
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(Spacing.lg),
            verticalArrangement = Arrangement.spacedBy(Spacing.lg)
        ) {
            SettingsBanner(
                title = "Pemutar Video",
                subtitle = "Pengaturan ini tersimpan dan otomatis diterapkan di pemutar",
                icon = Icons.Filled.PlayArrow
            )
            SettingsSection("Video & Audio") {
                SettingsChoiceRow(
                    title = "Kualitas Default",
                    options = listOf("Auto", "4K", "1080p", "720p", "480p"),
                    selected = settings.defaultQuality,
                    onSelect = { AppSettingsStore.updateQuality(it) }
                )
                SettingsChoiceRow(
                    title = "Bahasa Audio Default",
                    options = listOf("Indonesia", "English", "Auto"),
                    selected = settings.preferredAudioLang,
                    onSelect = { AppSettingsStore.updateAudioLang(it) }
                )
                SettingsChoiceRow(
                    title = "Rasio Layar Default",
                    options = listOf("Fit", "Fill", "Zoom"),
                    selected = settings.aspectMode,
                    onSelect = { AppSettingsStore.updateAspectMode(it) }
                )
            }
            SettingsSection("Subtitle & Putar") {
                SettingsChoiceRow(
                    title = "Bahasa Subtitle Default",
                    options = listOf("Indonesia", "English", "Off"),
                    selected = settings.preferredSubtitleLang,
                    onSelect = { AppSettingsStore.updateSubtitleLang(it) }
                )
                SettingsChoiceRow(
                    title = "Ukuran Teks Subtitle",
                    options = listOf("Kecil", "Sedang", "Besar", "XL"),
                    selected = settings.subtitleSize,
                    onSelect = { AppSettingsStore.updateSubtitleSize(it) }
                )
                SettingsToggleRow(
                    title = "Skip Intro Otomatis",
                    description = "Aktifkan opsi lewati intro di pemutar",
                    checked = settings.skipIntro,
                    onCheckedChange = { AppSettingsStore.updateSkipIntro(it) }
                )
            }
        }
    }
}
