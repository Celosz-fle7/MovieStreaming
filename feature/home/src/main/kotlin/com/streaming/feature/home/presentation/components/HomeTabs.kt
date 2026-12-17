package com.streaming.feature.home.presentation.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.streaming.feature.home.presentation.HomeTab

@Composable
fun HomeTabs(
    tabs: List<HomeTab>,
    selectedTabId: String,
    onSelect: (String) -> Unit
) {
    val selectedIndex = tabs.indexOfFirst { it.id == selectedTabId }.coerceAtLeast(0)
    TabRow(
        selectedTabIndex = selectedIndex,
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        tabs.forEach { tab ->
            Tab(
                selected = tab.id == selectedTabId,
                onClick = { onSelect(tab.id) },
                text = { Text(text = tab.label) }
            )
        }
    }
}
