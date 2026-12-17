package com.streaming.platform.tv.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.components.MovieCard
import androidx.compose.material3.Card

@Composable
fun TvPosterCard(title: String, onClick: () -> Unit = {}) {
    MovieCard(title = title, onClick = onClick, width = 200.dp, height = 300.dp)
}
