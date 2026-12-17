package com.streaming.platform.phone.components

import androidx.compose.runtime.Composable
import com.streaming.core.designsystem.components.MovieCard

@Composable
fun PhonePosterCard(title: String, onClick: () -> Unit = {}) {
    MovieCard(title = title, onClick = onClick)
}