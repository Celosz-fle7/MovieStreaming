package com.streaming.feature.search.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items as gridItems
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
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
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.components.MovieCard
import com.streaming.core.designsystem.theme.BackgroundDark
import com.streaming.core.designsystem.theme.PrimaryDark
import com.streaming.core.designsystem.theme.Spacing
import com.streaming.core.designsystem.theme.SurfaceDark
import com.streaming.core.network.newtv.NewTvClient
import com.streaming.core.network.newtv.NewTvSearchItem
import com.streaming.core.network.newtv.NewTvSession
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit

@Composable
fun SearchScreen(
    onOpenContent: (String) -> Unit = {},
    onBack: () -> Unit = {}
) {
    val context = LocalContext.current
    val client = remember { NewTvClient() }
    val posterCache = remember { mutableMapOf<String, String>() }
    var query by remember { mutableStateOf("") }
    var results by remember { mutableStateOf<List<NewTvSearchItem>>(emptyList()) }
    var posterUrls by remember { mutableStateOf<Map<String, String>>(emptyMap()) }
    var loading by remember { mutableStateOf(false) }
    var statusMessage by remember { mutableStateOf("Ketik judul film atau serial untuk mencari.") }

    LaunchedEffect(query) {
        NewTvSession.init(context)
        val trimmed = query.trim()
        if (trimmed.length < 2) {
            results = emptyList()
            posterUrls = emptyMap()
            loading = false
            statusMessage = "Ketik minimal 2 karakter untuk mencari."
            return@LaunchedEffect
        }
        val activeToken = NewTvSession.token
        if (activeToken.isNullOrBlank()) {
            results = emptyList()
            posterUrls = emptyMap()
            loading = false
            statusMessage = "Sesi provider belum aktif. Buka tab Home terlebih dahulu."
            return@LaunchedEffect
        }
        loading = true
        delay(350)
        val ott = NewTvSession.ott
        val response = runCatching {
            client.search(trimmed, ott, activeToken)
        }.getOrNull()
        val items = response?.items.orEmpty()
        results = items
        statusMessage = if (items.isEmpty()) "Tidak ada hasil untuk \"$trimmed\"." else "${items.size} hasil ditemukan"
        loading = false

        val cachedTemplate = NewTvSession.getCachedFeed(ott, NewTvSession.TAB_ALL)?.imgCdnV.orEmpty()
        if (cachedTemplate.isNotBlank()) {
            val mapped = items.associate { it.id to client.posterUrl(cachedTemplate, it.id) }
            posterCache.putAll(mapped)
            posterUrls = mapped
        } else if (items.isNotEmpty()) {
            val semaphore = Semaphore(6)
            val resolved = coroutineScope {
                items.take(12).map { item ->
                    async {
                        val existing = posterCache["$ott:${item.id}"]
                        if (!existing.isNullOrBlank()) {
                            item.id to existing
                        } else {
                            semaphore.withPermit {
                                val post = runCatching { client.fetchPost(item.id, ott, activeToken) }.getOrNull()
                                val url = if (post != null && post.posterTemplate.isNotBlank()) {
                                    client.posterUrl(post.posterTemplate, item.id)
                                } else ""
                                if (url.isNotBlank()) posterCache["$ott:${item.id}"] = url
                                item.id to url
                            }
                        }
                    }
                }.awaitAll().toMap()
            }
            posterUrls = resolved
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
            Row(
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .clip(RoundedCornerShape(50))
                    .background(SurfaceDark)
                    .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(50))
                    .padding(horizontal = Spacing.lg),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Filled.Search,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(19.dp)
                )
                Spacer(modifier = Modifier.width(Spacing.sm))
                BasicTextField(
                    value = query,
                    onValueChange = { query = it },
                    singleLine = true,
                    textStyle = MaterialTheme.typography.bodyMedium.copy(
                        color = MaterialTheme.colorScheme.onSurface
                    ),
                    cursorBrush = SolidColor(PrimaryDark),
                    modifier = Modifier.weight(1f),
                    decorationBox = { inner ->
                        Box(contentAlignment = Alignment.CenterStart) {
                            if (query.isEmpty()) {
                                Text(
                                    text = "Cari film, serial...",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            inner()
                        }
                    }
                )
                if (query.isNotEmpty()) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = "Hapus",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier
                            .size(18.dp)
                            .clickable { query = "" }
                    )
                }
            }
        }

        Text(
            text = statusMessage,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = Spacing.lg)
        )
        Spacer(modifier = Modifier.height(Spacing.sm))

        when {
            loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = PrimaryDark)
                }
            }
            results.isEmpty() -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(Spacing.sm),
                        modifier = Modifier.padding(horizontal = Spacing.xl)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Search,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(40.dp)
                        )
                        Text(
                            text = if (query.isBlank()) "Mulai Pencarian" else "Tidak ada hasil",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = statusMessage,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            else -> {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentPadding = PaddingValues(start = Spacing.lg, end = Spacing.lg, bottom = Spacing.xl, top = Spacing.xs),
                    horizontalArrangement = Arrangement.spacedBy(Spacing.sm),
                    verticalArrangement = Arrangement.spacedBy(Spacing.md)
                ) {
                    gridItems(results, key = { it.id }) { item ->
                        MovieCard(
                            title = item.title,
                            subtitle = "",
                            badge = null,
                            imageUrl = posterUrls[item.id].orEmpty(),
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
