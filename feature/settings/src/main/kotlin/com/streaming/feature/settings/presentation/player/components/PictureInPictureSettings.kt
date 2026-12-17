package com.streaming.feature.settings.presentation.player.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun PictureInPictureSettings(value: String = "") {
    Text(text = "PictureInPictureSettings" + if (value.isNotBlank()) ": $value" else "")
}
