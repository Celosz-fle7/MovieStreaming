package com.streaming.platform.tv.components

import androidx.compose.runtime.Composable
import com.streaming.core.designsystem.components.ContentItem
import com.streaming.core.designsystem.components.ContentRow

@Composable
fun TvContentCarousel(title: String, items: List<ContentItem>) {
    ContentRow(title = title, items = items, posterWidth = 200, posterHeight = 300)
}