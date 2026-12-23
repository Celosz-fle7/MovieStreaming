package com.streaming.feature.catalog.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items as gridItems
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.components.MovieCard
import com.streaming.core.designsystem.theme.BackgroundDark
import com.streaming.core.designsystem.theme.PrimaryDark
import com.streaming.core.designsystem.theme.Spacing
import com.streaming.core.network.newtv.NewTvClient
import com.streaming.core.network.newtv.NewTvMainFeed
import com.streaming.core.network.newtv.NewTvSession

private data class CatalogItem(
    val id: String,
    val imageUrl: String
)

@Composable
fun CatalogScreen(
    genre: String = "",
    onOpenContent: (String) -> Unit = {},
    onBack: () -> Unit = {}
) {
    val context = LocalContext.current
    val client = remember { NewTvClient() }
    val title = if (genre.isBlank()) "Katalog" else genre

    var feed by remember { mutableStateOf<NewTvMainFeed?>(NewTvSession.getCachedFeed(NewTvSession.ott, NewTvSession.TAB_ALL)) }
    var loading by remember { mutableStateOf(feed == null) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(genre, NewTvSession.ott) {
        NewTvSession.init(context)
        val ott = NewTvSession.ott
        val cached = NewTvSession.getCachedFeed(ott, NewTvSession.TAB_ALL)
        if (cached != null) {
            feed = cached
            loading = false
            return@LaunchedEffect
        }
        val activeToken = NewTvSession.token
        if (activeToken.isNullOrBlank()) {
            loading = false
            errorMessage = "Sesi provider belum aktif. Buka tab Home terlebih dahulu."
            return@LaunchedEffect
        }
        loading = true
        val fetched = runCatching { client.fetchMain(ott, NewTvSession.TAB_ALL, activeToken) }.getOrNull()
        if (fetched != null && fetched.shelves.isNotEmpty()) {
            feed = fetched
            errorMessage = null
        } else {
            errorMessage = "Katalog belum tersedia untuk kategori ini."
        }
        loading = false
    }

    val items = remember(feed, genre) {
        val currentFeed = feed ?: return@remember emptyList()
        val template = currentFeed.imgCdnV.orEmpty()
        val cleanGenre = genre.trim().lowercase()
        val shelves = if (cleanGenre.isBlank() || cleanGenre == "all" || cleanGenre == "semua" || cleanGenre == "katalog") {
            currentFeed.shelves
        } else {
            val matched = currentFeed.shelves.filter {
                it.category.lowercase().contains(cleanGenre) || cleanGenre.contains(it.category.lowercase())
            }
            if (matched.isNotEmpty()) matched else currentFeed.shelves
        }
        shelves.flatMap { it.ids }.distinct().map { id ->
            CatalogItem(
                id = id,
                imageUrl = client.posterUrl(template, id)
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
            .statusBarsPadding()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = Spacing.lg, vertical = Spacing.md),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(Spacing.md)
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .clickable(onClick = onBack),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.ArrowBack,
                    contentDescription = "Kembali",
                    tint = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.size(20.dp)
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "${items.size} judul",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        when {
            loading -> {
                Box(modifier = Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = PrimaryDark)
                }
            }
            items.isEmpty() -> {
                Box(modifier = Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(Spacing.sm),
                        modifier = Modifier.padding(horizontal = Spacing.xl)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Movie,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(40.dp)
                        )
                        Text(
                            text = "Katalog Belum Tersedia",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = errorMessage ?: "Coba buka tab Home untuk memuat ulang provider.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            else -> {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    contentPadding = PaddingValues(start = Spacing.lg, end = Spacing.lg, bottom = Spacing.xl, top = Spacing.xs),
                    horizontalArrangement = Arrangement.spacedBy(Spacing.sm),
                    verticalArrangement = Arrangement.spacedBy(Spacing.md)
                ) {
                    gridItems(items, key = { it.id }) { item ->
                        MovieCard(
                            title = "",
                            subtitle = "",
                            badge = null,
                            imageUrl = item.imageUrl,
                            rating = "",
                            width = 100.dp,
                            height = 150.dp,
                            onClick = { onOpenContent(item.id) }
                        )
                    }
                }
            }
        }
    }
}
