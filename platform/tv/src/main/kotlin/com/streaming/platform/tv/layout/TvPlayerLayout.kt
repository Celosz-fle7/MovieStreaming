package com.streaming.platform.tv.layout

import androidx.compose.runtime.Composable
import com.streaming.feature.player.presentation.PlayerScreen

@Composable
fun TvPlayerLayout(contentId: String, onBack: () -> Unit = {}) {
    PlayerScreen(contentId = contentId, episodeId = contentId, onBack = onBack)
}
