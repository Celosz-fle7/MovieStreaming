package com.streaming.platform.phone.components

import androidx.compose.runtime.Composable
import com.streaming.core.designsystem.components.MovieCard
import androidx.compose.material3.Card

@Composable
fun PhonePosterCard(title: String, onClick: () -> Unit = {}) {
    MovieCard(title = title, onClick = onClick)
}
