package com.streaming.feature.detail.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.focusGroup
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import com.streaming.core.network.newtv.UserLibraryStore
import com.streaming.core.network.newtv.LibraryItem
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Favorite
import android.widget.Toast
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.streaming.core.designsystem.components.MovieCard
import com.streaming.core.designsystem.components.MoviePoster
import com.streaming.core.designsystem.theme.BackgroundDark
import com.streaming.core.designsystem.theme.PrimaryDark
import com.streaming.core.designsystem.theme.Spacing
import com.streaming.core.network.newtv.NewTvClient
import com.streaming.core.network.newtv.NewTvEpisode
import com.streaming.core.network.newtv.NewTvPost
import com.streaming.core.network.newtv.NewTvSeason
import com.streaming.core.network.newtv.NewTvSession
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch

private data class RelatedItem(val id: String, val title: String, val imageUrl: String, val meta: String)

@Composable
fun DetailScreen(
    contentId: String = "",
    onPlay: (mainId: String, playId: String) -> Unit = { _, _ -> },
    onBack: () -> Unit = {},
    onOpenContent: (String) -> Unit = {}
) {
    val context = LocalContext.current
    val client = remember { NewTvClient() }
    val scope = rememberCoroutineScope()
    var post by remember(contentId) { mutableStateOf<NewTvPost?>(null) }
    var loading by remember(contentId) { mutableStateOf(true) }
    var error by remember(contentId) { mutableStateOf<String?>(null) }
    var episodes by remember(contentId) { mutableStateOf<List<NewTvEpisode>>(emptyList()) }
    var seasons by remember(contentId) { mutableStateOf<List<NewTvSeason>>(emptyList()) }
    var selectedSeasonId by remember(contentId) { mutableStateOf("") }
    var related by remember(contentId) { mutableStateOf<List<RelatedItem>>(emptyList()) }
    var inList by remember(contentId) { mutableStateOf(UserLibraryStore.isSaved(contentId)) }
    var isFavorite by remember(contentId) { mutableStateOf(UserLibraryStore.isFavorite(contentId)) }
    LaunchedEffect(contentId) {
        UserLibraryStore.init(context)
        inList = UserLibraryStore.isSaved(contentId)
        isFavorite = UserLibraryStore.isFavorite(contentId)
    }

    suspend fun loadSeason(seasonId: String) {
        if (seasonId.isBlank()) return
        val token = NewTvSession.token ?: return
        val page = client.fetchEpisodes(seasonId, NewTvSession.ott, token, 1)
        episodes = page.episodes
    }

    LaunchedEffect(contentId) {
        loading = true
        error = null
        val token = NewTvSession.token
        if (token.isNullOrBlank()) {
            val otp = client.requestOtp("111111")
            if (otp.ok && otp.token != null) NewTvSession.token = otp.token
        }
        val activeToken = NewTvSession.token
        if (activeToken.isNullOrBlank()) {
            error = "Sesi OTP belum aktif. Masukkan kode OTP terlebih dahulu."
            loading = false
            return@LaunchedEffect
        }
        val fetched = client.fetchPost(contentId, NewTvSession.ott, activeToken)
        if (fetched == null || fetched.status != "ok" || fetched.title.isBlank()) {
            error = if (fetched?.status == "otp") "Sesi kedaluwarsa, coba lagi" else "Gagal memuat detail konten"
            loading = false
            return@LaunchedEffect
        }
        post = fetched
        seasons = fetched.seasons
        val chosen = fetched.seasons.firstOrNull { it.selected } ?: fetched.seasons.firstOrNull()
        selectedSeasonId = chosen?.id.orEmpty()
        episodes = if (fetched.isSeries) {
            if (chosen != null) {
                client.fetchEpisodes(chosen.id, NewTvSession.ott, activeToken, 1).episodes
            } else fetched.episodes
        } else emptyList()
        related = coroutineScope {
            fetched.suggestIds.take(8).map { id ->
                async {
                    val p = client.fetchPost(id, NewTvSession.ott, activeToken)
                    if (p != null && p.status == "ok" && p.title.isNotBlank()) {
                        RelatedItem(
                            id = p.mainId.ifBlank { id },
                            title = p.title,
                            imageUrl = client.posterUrl(p.posterTemplate, id),
                            meta = listOf(p.year, if (p.isSeries) "Serial" else "Film").filter { it.isNotBlank() }.joinToString(" · ")
                        )
                    } else null
                }
            }.awaitAll().filterNotNull()
        }
        loading = false
    }

    val displayTitle = post?.title?.takeIf { it.isNotBlank() } ?: "Detail Konten"
    val backdropUrl = post?.let { client.posterUrl(it.posterTemplate, it.mainId) }.orEmpty()
    val metaLine = post?.let { p -> listOf(p.year, p.runtime).filter { it.isNotBlank() }.joinToString(" · ") }.orEmpty()
    val ua = post?.ua?.takeIf { it.isNotBlank() }.orEmpty()
    val overview = post?.desc?.takeIf { it.isNotBlank() }.orEmpty()
    val genres = post?.genres?.takeIf { it.isNotEmpty() }.orEmpty()

    BackHandler(onBack = onBack)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
            .focusGroup()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(430.dp)
            ) {
                if (backdropUrl.isNotBlank()) {
                    AsyncImage(
                        model = ImageRequest.Builder(LocalContext.current)
                            .data(backdropUrl)
                            .crossfade(300)
                            .build(),
                        contentDescription = displayTitle,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .graphicsLayer {
                                scaleX = 1.2f
                                scaleY = 1.2f
                            }
                            .blur(26.dp)
                    )
                }
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(Color(0x6607070D), Color(0x9907070D), BackgroundDark)
                            )
                        )
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = Spacing.lg, vertical = Spacing.sm),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    GlassCircleButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Kembali",
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    GlassCircleButton(onClick = {
                        UserLibraryStore.init(context)
                        val savedId = post?.mainId?.ifBlank { contentId } ?: contentId
                        val added = UserLibraryStore.toggleSaved(
                            LibraryItem(id = savedId, title = displayTitle, imageUrl = backdropUrl, meta = metaLine)
                        )
                        inList = added
                        Toast.makeText(context, if (added) "Disimpan ke Daftar Saya" else "Dihapus dari Daftar Saya", Toast.LENGTH_SHORT).show()
                    }) {
                        Icon(
                            imageVector = if (inList) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                            contentDescription = "Simpan",
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
                Row(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .fillMaxWidth()
                        .padding(horizontal = Spacing.xl, vertical = Spacing.lg),
                    horizontalArrangement = Arrangement.spacedBy(Spacing.md),
                    verticalAlignment = Alignment.Bottom
                ) {
                    MoviePoster(
                        title = displayTitle,
                        imageUrl = backdropUrl,
                        width = 112.dp,
                        height = 168.dp,
                        cornerRadius = 18.dp
                    )
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(Spacing.xs)
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            if (ua.isNotBlank()) {
                                Text(
                                    text = ua,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White,
                                    modifier = Modifier
                                        .background(PrimaryDark, RoundedCornerShape(6.dp))
                                        .padding(horizontal = 7.dp, vertical = 2.dp)
                                )
                            }
                            val typeLabel = when {
                                post?.isSeries == true && episodes.isNotEmpty() -> "Serial • ${episodes.size} Episode"
                                post?.isSeries == true -> "Serial TV"
                                post != null -> "Film"
                                else -> ""
                            }
                            if (typeLabel.isNotBlank()) {
                                Text(
                                    text = typeLabel,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White,
                                    modifier = Modifier
                                        .background(Color.White.copy(alpha = 0.16f), RoundedCornerShape(6.dp))
                                        .padding(horizontal = 7.dp, vertical = 2.dp)
                                )
                            }
                        }
                        Text(
                            text = displayTitle,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
                            maxLines = 3
                        )
                        Text(
                            text = metaLine,
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White.copy(alpha = 0.7f)
                        )
                    }
                }
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = Spacing.xl, vertical = Spacing.lg),
                verticalArrangement = Arrangement.spacedBy(Spacing.lg)
            ) {
                if (loading) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(vertical = Spacing.lg),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        CircularProgressIndicator(color = PrimaryDark)
                    }
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(Spacing.md)
                ) {
                    Row(
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .clip(RoundedCornerShape(50))
                            .background(
                                Brush.horizontalGradient(listOf(PrimaryDark, Color(0xFFFF5C8A)))
                            )
                            .clickable {
                                val mainId = post?.mainId?.ifBlank { contentId } ?: contentId
                                val playId = if (post?.isSeries == true) {
                                    episodes.firstOrNull()?.id ?: mainId
                                } else mainId
                                onPlay(mainId, playId)
                            },
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.PlayArrow,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(Spacing.xs))
                        Text(
                            text = if (post?.isSeries == true) "Tonton Episode 1" else "Tonton Sekarang",
                            style = MaterialTheme.typography.labelLarge,
                            color = Color.White
                        )
                    }
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                            .clickable {
                                UserLibraryStore.init(context)
                                val savedId = post?.mainId?.ifBlank { contentId } ?: contentId
                                val added = UserLibraryStore.toggleSaved(
                                    LibraryItem(
                                        id = savedId,
                                        title = displayTitle,
                                        imageUrl = backdropUrl,
                                        meta = metaLine
                                    )
                                )
                                inList = added
                                Toast.makeText(
                                    context,
                                    if (added) "Disimpan ke Daftar Saya" else "Dihapus dari Daftar Saya",
                                    Toast.LENGTH_SHORT
                                ).show()
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (inList) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                            contentDescription = "Daftar Saya",
                            tint = if (inList) PrimaryDark else MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                            .clickable {
                                UserLibraryStore.init(context)
                                val favId = post?.mainId?.ifBlank { contentId } ?: contentId
                                val added = UserLibraryStore.toggleFavorite(
                                    LibraryItem(
                                        id = favId,
                                        title = displayTitle,
                                        imageUrl = backdropUrl,
                                        meta = metaLine
                                    )
                                )
                                isFavorite = added
                                Toast.makeText(
                                    context,
                                    if (added) "Ditambahkan ke Favorit" else "Dihapus dari Favorit",
                                    Toast.LENGTH_SHORT
                                ).show()
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                            contentDescription = "Favorit",
                            tint = if (isFavorite) Color(0xFFFF5C8A) else MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
                if (error != null) {
                    Text(
                        text = error ?: "",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.error
                    )
                }
                if (genres.isNotEmpty()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
                    ) {
                        genres.forEach { genre ->
                            Text(
                                text = genre,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier
                                    .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(50))
                                    .padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
                Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                    Text(
                        text = "Sinopsis",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = overview.ifBlank { "Sinopsis belum tersedia untuk judul ini." },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                if (post?.isSeries == true) {
                    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                        Text(
                            text = "Episode",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        if (seasons.isNotEmpty()) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
                            ) {
                                seasons.forEach { season ->
                                    val selected = season.id == selectedSeasonId
                                    Text(
                                        text = season.label.ifBlank { "Season" },
                                        style = MaterialTheme.typography.labelMedium,
                                        color = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(50))
                                            .background(
                                                if (selected) PrimaryDark else MaterialTheme.colorScheme.surfaceVariant
                                            )
                                            .clickable {
                                                selectedSeasonId = season.id
                                                scope.launch { loadSeason(season.id) }
                                            }
                                            .padding(horizontal = 14.dp, vertical = 8.dp)
                                    )
                                }
                            }
                        }
                        episodes.forEach { episode ->
                            EpisodeRow(
                                title = "Ep ${episode.ep} · ${episode.title}",
                                desc = episode.desc,
                                onClick = {
                                    onPlay(post?.mainId?.ifBlank { contentId } ?: contentId, episode.id)
                                }
                            )
                        }
                    }
                }
                if (related.isNotEmpty()) {
                    Column(verticalArrangement = Arrangement.spacedBy(Spacing.md)) {
                        Text(
                            text = "Mirip dengan ini",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        LazyRow(
                            contentPadding = PaddingValues(end = Spacing.xl),
                            horizontalArrangement = Arrangement.spacedBy(Spacing.md)
                        ) {
                            items(related, key = { it.id }) { relatedItem ->
                                MovieCard(
                                    title = relatedItem.title,
                                    subtitle = relatedItem.meta,
                                    imageUrl = relatedItem.imageUrl,
                                    width = 116.dp,
                                    height = 174.dp,
                                    onClick = { onOpenContent(relatedItem.id) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EpisodeRow(
    title: String,
    desc: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(MaterialTheme.colorScheme.surface)
            .clickable(onClick = onClick)
            .padding(horizontal = Spacing.md, vertical = Spacing.md),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(Spacing.md)
    ) {
        Box(
            modifier = Modifier
                .size(34.dp)
                .clip(CircleShape)
                .background(PrimaryDark.copy(alpha = 0.18f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Filled.PlayArrow,
                contentDescription = null,
                tint = PrimaryDark,
                modifier = Modifier.size(18.dp)
            )
        }
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            if (desc.isNotBlank()) {
                Text(
                    text = desc,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun GlassCircleButton(
    onClick: () -> Unit,
    content: @Composable () -> Unit
) {
    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(Color.Black.copy(alpha = 0.42f))
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        content()
    }
}
