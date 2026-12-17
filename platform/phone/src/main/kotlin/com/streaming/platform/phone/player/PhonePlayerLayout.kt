package com.streaming.platform.phone.player

import androidx.compose.runtime.Composable
import com.streaming.feature.player.presentation.PlayerScreen

@Composable
fun PhonePlayerLayout(contentId: String, onBack: () -> Unit = {}) {
    PlayerScreen(contentId = contentId, onBack = onBack)
}