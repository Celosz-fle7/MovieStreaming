package com.streaming.feature.player.presentation

import android.view.ViewGroup
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.datasource.DefaultHttpDataSource
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.hls.HlsMediaSource
import androidx.media3.ui.PlayerView
import com.streaming.core.designsystem.components.MovieCard
import com.streaming.core.designsystem.theme.BackgroundDark
import com.streaming.core.designsystem.theme.PrimaryDark
import com.streaming.core.designsystem.theme.Spacing
import com.streaming.core.network.newtv.NewTvClient
import com.streaming.core.network.newtv.NewTvEpisode
import com.streaming.core.network.newtv.NewTvPost
import com.streaming.core.network.newtv.NewTvSession
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope

private data class PlayerSuggestion(
    val id: String,
    val title: String,
    val imageUrl: String,
    val meta: String
)

@Composable
fun PlayerScreen(
    contentId: String = "",
    episodeId: String = contentId,
    onBack: () -> Unit = {},
    onOpenContent: (String) -> Unit = {}
) {
    val context = LocalContext.current
    val client = remember { NewTvClient() }
    val exoPlayer = remember {
        ExoPlayer.Builder(context).build().apply { playWhenReady = true }
    }
    var post by remember { mutableStateOf<NewTvPost?>(null) }
    var episodes by remember { mutableStateOf<List<NewTvEpisode>>(emptyList()) }
    var suggestions by remember { mutableStateOf<List<PlayerSuggestion>>(emptyList()) }
    var currentPlayId by remember { mutableStateOf(episodeId.ifBlank { contentId }) }
    var currentEpTitle by remember { mutableStateOf("") }
    var videoUrl by remember { mutableStateOf<String?>(null) }
    var videoReferer by remember { mutableStateOf("https://net89.cc") }
    var loading by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf<String?>(null) }
    var playerError by remember { mutableStateOf<String?>(null) }
    var reloadKey by remember { mutableStateOf(0) }

    DisposableEffect(Unit) {
        val listener = object : Player.Listener {
            override fun onPlayerError(err: PlaybackException) {
                playerError = "Gagal memutar stream: ${err.errorCodeName}"
            }
        }
        exoPlayer.addListener(listener)
        onDispose {
            exoPlayer.removeListener(listener)
            exoPlayer.release()
        }
    }

    LaunchedEffect(contentId) {
        val activeToken = ensureToken(client)
        if (activeToken.isNullOrBlank()) return@LaunchedEffect
        val p = client.fetchPost(contentId, NewTvSession.ott, activeToken)
        if (p != null && p.status == "ok") {
            post = p
            val chosen = p.seasons.firstOrNull { it.selected } ?: p.seasons.firstOrNull()
            episodes = if (p.isSeries) {
                if (chosen != null) {
                    client.fetchEpisodes(chosen.id, NewTvSession.ott, activeToken, 1).episodes
                } else p.episodes
            } else emptyList()
            suggestions = coroutineScope {
                p.suggestIds.take(8).map { id ->
                    async {
                        val sp = client.fetchPost(id, NewTvSession.ott, activeToken)
                        if (sp != null && sp.status == "ok" && sp.title.isNotBlank()) {
                            PlayerSuggestion(
                                id = sp.mainId.ifBlank { id },
                                title = sp.title,
                                imageUrl = client.posterUrl(sp.posterTemplate, id),
                                meta = listOf(sp.year, if (sp.isSeries) "Serial" else "Film")
                                    .filter { it.isNotBlank() }.joinToString(" · ")
                            )
                        } else null
                    }
                }.awaitAll().filterNotNull()
            }
        }
    }

    LaunchedEffect(currentPlayId, reloadKey) {
        loading = true
        error = null
        playerError = null
        val token = ensureToken(client)
        if (token.isNullOrBlank()) {
            error = "Sesi OTP belum aktif. Tutup pemutar lalu masukkan kode OTP."
            loading = false
            return@LaunchedEffect
        }
        var result = client.resolvePlayback(currentPlayId, NewTvSession.ott, token)
        if (result?.status == "otp") {
            val fresh = ensureToken(client, force = true)
            if (!fresh.isNullOrBlank()) {
                result = client.resolvePlayback(currentPlayId, NewTvSession.ott, fresh)
            }
        }
        if (result == null) {
            error = "Tidak dapat terhubung ke server"
            loading = false
            return@LaunchedEffect
        }
        if (result.status != "ok" || result.videoLink.isNullOrBlank()) {
            error = result.message ?: "Sumber video tidak tersedia (status: ${result.status})"
            loading = false
            return@LaunchedEffect
        }
        videoReferer = result.referer.ifBlank { "https://net89.cc" }
        videoUrl = result.videoLink
        currentEpTitle = result.epTitle
        loading = false
    }

    LaunchedEffect(videoUrl, videoReferer) {
        val url = videoUrl ?: return@LaunchedEffect
        val dataSourceFactory = DefaultHttpDataSource.Factory()
            .setDefaultRequestProperties(
                mapOf(
                    "Referer" to videoReferer,
                    "User-Agent" to "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:136.0) Gecko/20100101 Firefox/136.0 /OS.GatuNewTV v1.0"
                )
            )
            .setAllowCrossProtocolRedirects(true)
        val mediaSource = HlsMediaSource.Factory(dataSourceFactory)
            .createMediaSource(MediaItem.fromUri(url))
        exoPlayer.setMediaSource(mediaSource)
        exoPlayer.prepare()
        exoPlayer.playWhenReady = true
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            AndroidView(
                factory = { ctx ->
                    PlayerView(ctx).apply {
                        player = exoPlayer
                        useController = true
                        layoutParams = ViewGroup.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            ViewGroup.LayoutParams.MATCH_PARENT
                        )
                    }
                },
                modifier = Modifier.fillMaxSize()
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(Spacing.md),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color.Black.copy(alpha = 0.55f))
                        .clickable(onClick = onBack),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.ArrowBack,
                        contentDescription = "Kembali",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Spacer(modifier = Modifier.width(Spacing.sm))
                Text(
                    text = post?.title?.ifBlank { "Memutar video" } ?: "Memutar video",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier
                        .weight(1f)
                        .background(Color.Black.copy(alpha = 0.35f), RoundedCornerShape(8.dp))
                        .padding(horizontal = Spacing.sm, vertical = 4.dp)
                )
            }
            val shownError = playerError ?: error
            if (loading) {
                CircularProgressIndicator(
                    color = Color.White,
                    modifier = Modifier.align(Alignment.Center)
                )
            } else if (shownError != null) {
                Column(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(horizontal = Spacing.xl),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(Spacing.sm)
                ) {
                    Text(
                        text = shownError,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White
                    )
                    Text(
                        text = "Coba lagi",
                        style = MaterialTheme.typography.labelLarge,
                        color = PrimaryDark,
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(Color.White.copy(alpha = 0.08f))
                            .clickable {
                                playerError = null
                                reloadKey += 1
                            }
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }
            }
        }
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
            color = BackgroundDark
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = Spacing.lg, vertical = Spacing.md),
                verticalArrangement = Arrangement.spacedBy(Spacing.sm)
            ) {
                item(key = "now-playing") {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = post?.title?.ifBlank { "Now Playing" } ?: "Now Playing",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        val meta = listOfNotNull(
                            post?.year?.takeIf { it.isNotBlank() },
                            post?.runtime?.takeIf { it.isNotBlank() },
                            currentEpTitle?.takeIf { it.isNotBlank() }
                        ).joinToString(" · ")
                        if (meta.isNotBlank()) {
                            Text(
                                text = meta,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
                if (episodes.isNotEmpty()) {
                    item(key = "episodes-header") {
                        Text(
                            text = "Daftar Episode",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.padding(top = Spacing.sm)
                        )
                    }
                    items(episodes, key = { it.id }) { episode ->
                        val selected = episode.id == currentPlayId
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    if (selected) PrimaryDark.copy(alpha = 0.22f)
                                    else MaterialTheme.colorScheme.surface
                                )
                                .clickable { currentPlayId = episode.id }
                                .padding(horizontal = Spacing.md, vertical = Spacing.sm),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(30.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (selected) PrimaryDark else MaterialTheme.colorScheme.surfaceVariant
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.PlayArrow,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Episode ${episode.ep} · ${episode.title}",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                if (episode.desc.isNotBlank()) {
                                    Text(
                                        text = episode.desc,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }
                if (suggestions.isNotEmpty()) {
                    item(key = "suggestions-header") {
                        Text(
                            text = "Saran Konten Lain",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.padding(top = Spacing.sm)
                        )
                    }
                    item(key = "suggestions-row") {
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(Spacing.md)
                        ) {
                            items(suggestions, key = { it.id }) { suggestion ->
                                MovieCard(
                                    title = suggestion.title,
                                    subtitle = suggestion.meta,
                                    imageUrl = suggestion.imageUrl,
                                    width = 104.dp,
                                    height = 156.dp,
                                    onClick = { onOpenContent(suggestion.id) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

private suspend fun ensureToken(client: NewTvClient, force: Boolean = false): String? {
    if (!force) {
        NewTvSession.token?.takeIf { it.isNotBlank() }?.let { return it }
    }
    val otp = client.requestOtp("111111")
    if (otp.ok && otp.token != null) {
        NewTvSession.token = otp.token
        return otp.token
    }
    return null
}
