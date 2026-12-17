package com.streaming.feature.catalog.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.components.MovieCard
import com.streaming.core.designsystem.theme.Spacing

private data class CatalogItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val badge: String?
)

private val sampleCatalogTitles = listOf(
    "Night Horizon",
    "Silent City",
    "Echo Valley",
    "Last Signal",
    "The Long Road",
    "Paper Moon",
    "Blue Harbor",
    "Midnight Run",
    "Open Water",
    "Fresh Start",
    "Static",
    "Real Steel"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatalogScreen(
    genre: String = "",
    onOpenContent: (String) -> Unit = {},
    onBack: () -> Unit = {}
) {
    val title = if (genre.isBlank()) "Katalog" else genre
    val items = remember(genre) {
        val prefix = genre.ifBlank { "all" }.lowercase().replace(" ", "-")
        sampleCatalogTitles.mapIndexed { index, name ->
            CatalogItem(
                id = "$prefix-${index + 1}",
                title = name,
                subtitle = genre.ifBlank { "Semua Katalog" },
                badge = when {
                    index % 4 == 0 -> "4K"
                    index % 3 == 0 -> "HD"
                    else -> null
                }
            )
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(Spacing.lg),
            horizontalArrangement = Arrangement.spacedBy(Spacing.sm),
            verticalArrangement = Arrangement.spacedBy(Spacing.md)
        ) {
            items(items, key = { it.id }) { item ->
                MovieCard(
                    title = item.title,
                    subtitle = item.subtitle,
                    badge = item.badge,
                    onClick = { onOpenContent(item.id) },
                    width = 100.dp,
                    height = 150.dp
                )
            }
        }
    }
}
