package com.streaming.platform.tv.components

import androidx.compose.runtime.Composable
import com.streaming.core.designsystem.components.ContentItem
import com.streaming.core.designsystem.components.ContentRow

@Composable
fun TvFocusableRow(title: String, items: List<ContentItem>, onItemClick: (ContentItem) -> Unit = {}) {
    ContentRow(title = title, items = items, onItemClick = onItemClick, posterWidth = 200, posterHeight = 300)
}