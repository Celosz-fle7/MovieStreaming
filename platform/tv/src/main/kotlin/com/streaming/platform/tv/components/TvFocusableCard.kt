package com.streaming.platform.tv.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.components.MoviePoster
import androidx.compose.material3.Card

@Composable
fun TvFocusableCard(title: String, onClick: () -> Unit = {}) {
    Box(modifier = Modifier.padding(8.dp).clickable(onClick = onClick)) {
        MoviePoster(title = title, width = 200.dp, height = 300.dp)
    }
}
