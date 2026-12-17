package com.streaming.feature.settings.presentation.player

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
fun PlayerSettingsScreen(onBack: () -> Unit = {}) {
    Scaffold(topBar = { TopAppBar(title = { Text("Player Settings") }) }) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(Spacing.lg),
            verticalArrangement = Arrangement.spacedBy(Spacing.lg)
        ) {

            SettingsBanner(title = "Player", subtitle = "Quality, audio, subtitle, autoplay and PiP", icon = Icons.Filled.PlayArrow)
            SettingsSection("Video & Audio") {
            var default_quality by remember { mutableStateOf("Auto") }
            SettingsChoiceRow(title = "Default Quality", options = listOf("Auto", "4K", "1080p", "720p", "480p"), selected = default_quality, onSelect = { default_quality = it })
            var audio_language by remember { mutableStateOf("Default") }
            SettingsChoiceRow(title = "Audio Language", options = listOf("Default", "Indonesian", "English"), selected = audio_language, onSelect = { audio_language = it })
            var subtitle_language by remember { mutableStateOf("Off") }
            SettingsChoiceRow(title = "Subtitle Language", options = listOf("Off", "Indonesian", "English"), selected = subtitle_language, onSelect = { subtitle_language = it })
            var playback_speed by remember { mutableStateOf("1x") }
            SettingsChoiceRow(title = "Playback Speed", options = listOf("0.5x", "0.75x", "1x", "1.25x", "1.5x", "2x"), selected = playback_speed, onSelect = { playback_speed = it })
            }
            SettingsSection("Playback Behaviour") {
            var auto_play by remember { mutableStateOf(true) }
            SettingsToggleRow(title = "Auto Play", description = "Play next episode automatically", checked = auto_play, onCheckedChange = { auto_play = it })
            var skip_intro by remember { mutableStateOf(true) }
            SettingsToggleRow(title = "Skip Intro", description = "Show skip intro button", checked = skip_intro, onCheckedChange = { skip_intro = it })
            var next_episode by remember { mutableStateOf(true) }
            SettingsToggleRow(title = "Next Episode", description = "Show next episode overlay", checked = next_episode, onCheckedChange = { next_episode = it })
            var data_saver by remember { mutableStateOf(false) }
            SettingsToggleRow(title = "Data Saver", description = "Prefer lower bitrate on mobile", checked = data_saver, onCheckedChange = { data_saver = it })
            var picture_in_picture by remember { mutableStateOf(true) }
            SettingsToggleRow(title = "Picture in Picture", description = "Continue playing in PiP", checked = picture_in_picture, onCheckedChange = { picture_in_picture = it })
            }
            TextButton(onClick = onBack) { Text("Back") }
        }
    }
}
