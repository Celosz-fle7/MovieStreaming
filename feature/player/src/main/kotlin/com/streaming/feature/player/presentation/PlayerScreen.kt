package com.streaming.feature.player.presentation

import android.util.TypedValue
import android.view.ViewGroup
import com.streaming.core.network.newtv.AppSettingsStore
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector
import androidx.media3.common.C
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.FullscreenExit
import androidx.compose.material.icons.filled.Fullscreen
import androidx.compose.material.icons.filled.AspectRatio
import androidx.compose.foundation.layout.aspectRatio
import androidx.core.view.WindowInsetsControllerCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowCompat
import kotlinx.coroutines.delay
import android.content.res.Configuration
import android.content.pm.ActivityInfo
import android.app.Activity
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.foundation.focusGroup
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ClosedCaption
import androidx.compose.material.icons.filled.Dns
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.datasource.DefaultHttpDataSource
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.hls.HlsMediaSource
import androidx.media3.ui.AspectRatioFrameLayout
import androidx.media3.ui.PlayerView
import com.streaming.core.designsystem.components.MovieCard
import com.streaming.core.designsystem.theme.BackgroundDark
import com.streaming.core.designsystem.theme.FocusGlowIndigo
import com.streaming.core.designsystem.theme.OutlineDark
import com.streaming.core.designsystem.theme.PrimaryDark
import com.streaming.core.designsystem.theme.Spacing
import com.streaming.core.designsystem.theme.SurfaceDark
import com.streaming.core.network.newtv.NewTvClient
import com.streaming.core.network.newtv.NewTvEpisode
import com.streaming.core.network.newtv.NewTvPost
import com.streaming.core.network.newtv.NewTvSession
import com.streaming.core.network.newtv.WatchHistoryItem
import com.streaming.core.network.newtv.UserLibraryStore
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope

private data class PlayerSuggestion(
    val id: String,
    val title: String,
    val imageUrl: String,
    val meta: String
)

private const val AUTO_SERVER_LABEL = "Server Utama (Otomatis)"

private val availableAudioTracks = listOf(
    "Bahasa Indonesia (5.1)",
    "English (Stereo)",
    "Original Audio"
)

private val availableSubtitles = listOf(
    "Bahasa Indonesia",
    "English",
    "Off"
)

private val availableQualities = listOf("Auto", "1080p", "720p", "480p")
private val availableSpeeds = listOf(0.75f, 1.0f, 1.25f, 1.5f, 2.0f)

private enum class PlayerPanelTab(val title: String) {
    SERVER("Pilih Server"),
    AUDIO("Mode Audio & Bahasa"),
    SUBTITLE("Subtitle & Ukuran Teks"),
    MORE("Pengaturan Lain"),
    EPISODES("Daftar Episode")
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PlayerScreen(
    contentId: String = "",
    episodeId: String = contentId,
    onBack: () -> Unit = {},
    onOpenContent: (String) -> Unit = {}
) {
    val context = LocalContext.current
    val client = remember { NewTvClient() }
    LaunchedEffect(Unit) { AppSettingsStore.init(context) }
    val savedPrefs = remember { AppSettingsStore.settings.value }
    val exoPlayer = remember {
        val trackSelector = DefaultTrackSelector(context).apply {
            setParameters(
                buildUponParameters()
                    .setPreferredAudioLanguages("id", "ind")
                    .setPreferredTextLanguages("id", "ind")
            )
        }
        ExoPlayer.Builder(context)
            .setTrackSelector(trackSelector)
            .build()
            .apply { playWhenReady = true }
    }
    var playerViewRef by remember { mutableStateOf<PlayerView?>(null) }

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

    // Locked Player Settings Overlay State (separate popup per button)
    var activePanelTab by remember { mutableStateOf<PlayerPanelTab?>(null) }
    val overlayCloseFocusRequester = remember { FocusRequester() }

    // Detect Android TV so playback always opens fullscreen landscape without portrait lock
    val activity = context as? Activity
    val isTv = remember(context) {
        (context.resources.configuration.uiMode and Configuration.UI_MODE_TYPE_MASK) == Configuration.UI_MODE_TYPE_TELEVISION
    }
    val initialOrientation = remember { activity?.requestedOrientation ?: ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED }

    // TV remote Back closes the active overlay popup before exiting the player
    BackHandler(enabled = activePanelTab != null) {
        activePanelTab = null
    }

    LaunchedEffect(activePanelTab) {
        if (activePanelTab != null) {
            runCatching { overlayCloseFocusRequester.requestFocus() }
        }
    }

    // YouTube-style default on Phone (portrait top 16:9 + episodes/suggestions below).
    // On Android TV, always start fullscreen landscape with hidden system bars.
    var isFullscreen by remember(isTv) { mutableStateOf(isTv) }

    LaunchedEffect(isFullscreen, isTv) {
        if (activity != null) {
            val controller = WindowCompat.getInsetsController(activity.window, activity.window.decorView)
            if (isFullscreen) {
                if (!isTv) {
                    activity.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE
                }
                controller.systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
                controller.hide(WindowInsetsCompat.Type.systemBars())
            } else {
                if (!isTv) {
                    activity.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
                }
                controller.show(WindowInsetsCompat.Type.systemBars())
            }
        }
    }

    BackHandler(enabled = activePanelTab == null && isFullscreen && !isTv) {
        isFullscreen = false
    }
    var selectedAudioTrack by remember { mutableStateOf(availableAudioTracks.first()) }
    var selectedAudioMode by remember { mutableStateOf(AudioMode.CINEMA) }
    var selectedSubtitle by remember { mutableStateOf(availableSubtitles.first()) }
    var selectedSubtitleSize by remember {
        mutableStateOf(
            when (savedPrefs.subtitleSize) {
                "Kecil" -> SubtitleSize.SMALL
                "Besar" -> SubtitleSize.LARGE
                "XL" -> SubtitleSize.XL
                else -> SubtitleSize.MEDIUM
            }
        )
    }
    var selectedQuality by remember { mutableStateOf(savedPrefs.defaultQuality) }
    var selectedSpeed by remember { mutableStateOf(1.0f) }
    var selectedAspectMode by remember {
        mutableStateOf(
            when (savedPrefs.aspectMode) {
                "Fill" -> VideoAspectMode.FILL
                "Zoom" -> VideoAspectMode.ZOOM
                else -> VideoAspectMode.FIT
            }
        )
    }
    var skipIntroEnabled by remember { mutableStateOf(savedPrefs.skipIntro) }

    DisposableEffect(Unit) {
        val listener = object : Player.Listener {
            override fun onPlayerError(err: PlaybackException) {
                playerError = "Gagal memutar stream: ${err.errorCodeName}"
            }
            private var didAutoResume = false
            override fun onIsPlayingChanged(playing: Boolean) {
                if (playing && !didAutoResume) {
                    didAutoResume = true
                    val saved = UserLibraryStore.getHistoryItem(contentId, currentPlayId)
                    if (saved != null && saved.positionMs > 5_000L && saved.progress < 0.95f) {
                        exoPlayer.seekTo(saved.positionMs)
                    }
                }
            }
        }
        exoPlayer.addListener(listener)
        onDispose {
            post?.let { p ->
                val mainId = p.mainId.ifBlank { contentId }
                UserLibraryStore.recordHistory(
                    WatchHistoryItem(
                        id = mainId,
                        episodeId = currentPlayId,
                        title = p.title.ifBlank { "Konten" },
                        episodeTitle = currentEpTitle,
                        imageUrl = client.posterUrl(p.posterTemplate, mainId),
                        meta = listOf(p.year, if (p.isSeries) "Serial" else "Film").filter { it.isNotBlank() }.joinToString(" · "),
                        positionMs = exoPlayer.currentPosition.coerceAtLeast(0L),
                        durationMs = exoPlayer.duration.coerceAtLeast(0L)
                    )
                )
            }
            activity?.let { act ->
                if (!isTv) {
                    act.requestedOrientation = initialOrientation
                }
                WindowCompat.getInsetsController(act.window, act.window.decorView)
                    .show(WindowInsetsCompat.Type.systemBars())
            }
            exoPlayer.removeListener(listener)
            exoPlayer.release()
        }
    }

    // Persist watch history & playback progress every 10s so My List > Riwayat stays synced
    LaunchedEffect(contentId, currentPlayId, post, currentEpTitle) {
        UserLibraryStore.init(context)
        val p = post ?: return@LaunchedEffect
        val mainId = p.mainId.ifBlank { contentId }
        val poster = client.posterUrl(p.posterTemplate, mainId)
        val meta = listOf(p.year, if (p.isSeries) "Serial" else "Film").filter { it.isNotBlank() }.joinToString(" · ")
        while (true) {
            UserLibraryStore.recordHistory(
                WatchHistoryItem(
                    id = mainId,
                    episodeId = currentPlayId,
                    title = p.title.ifBlank { "Konten" },
                    episodeTitle = currentEpTitle,
                    imageUrl = poster,
                    meta = meta,
                    positionMs = exoPlayer.currentPosition.coerceAtLeast(0L),
                    durationMs = exoPlayer.duration.coerceAtLeast(0L)
                )
            )
            delay(10_000L)
        }
    }

    // Apply live playback settings to ExoPlayer / PlayerView
    // Apply live audio & subtitle language selection to ExoPlayer TrackSelector
    LaunchedEffect(selectedAudioTrack) {
        val params = exoPlayer.trackSelectionParameters.buildUpon()
        when {
            selectedAudioTrack.contains("Indonesia", ignoreCase = true) ->
                params.setPreferredAudioLanguages("id", "ind")
            selectedAudioTrack.contains("English", ignoreCase = true) ->
                params.setPreferredAudioLanguages("en", "eng")
            else -> params.setPreferredAudioLanguages()
        }
        exoPlayer.trackSelectionParameters = params.build()
    }

    LaunchedEffect(selectedQuality) {
        val params = exoPlayer.trackSelectionParameters.buildUpon()
        when (selectedQuality) {
            "1080p" -> params.setMaxVideoSize(Int.MAX_VALUE, 1080)
            "720p" -> params.setMaxVideoSize(Int.MAX_VALUE, 720)
            "480p" -> params.setMaxVideoSize(Int.MAX_VALUE, 480)
            else -> params.clearVideoSizeConstraints()
        }
        exoPlayer.trackSelectionParameters = params.build()
    }

    LaunchedEffect(selectedSubtitle) {
        val params = exoPlayer.trackSelectionParameters.buildUpon()
        when {
            selectedSubtitle.equals("Off", ignoreCase = true) ->
                params.setTrackTypeDisabled(C.TRACK_TYPE_TEXT, true)
            selectedSubtitle.contains("Indonesia", ignoreCase = true) ->
                params.setTrackTypeDisabled(C.TRACK_TYPE_TEXT, false).setPreferredTextLanguages("id", "ind")
            selectedSubtitle.contains("English", ignoreCase = true) ->
                params.setTrackTypeDisabled(C.TRACK_TYPE_TEXT, false).setPreferredTextLanguages("en", "eng")
            else ->
                params.setTrackTypeDisabled(C.TRACK_TYPE_TEXT, false)
        }
        exoPlayer.trackSelectionParameters = params.build()
    }

    LaunchedEffect(selectedSpeed) {
        exoPlayer.setPlaybackSpeed(selectedSpeed)
    }

    LaunchedEffect(selectedSubtitleSize, playerViewRef) {
        playerViewRef?.subtitleView?.setFixedTextSize(
            TypedValue.COMPLEX_UNIT_SP,
            selectedSubtitleSize.sizeSp
        )
    }

    LaunchedEffect(selectedAspectMode, playerViewRef) {
        playerViewRef?.resizeMode = when (selectedAspectMode) {
            VideoAspectMode.FIT -> AspectRatioFrameLayout.RESIZE_MODE_FIT
            VideoAspectMode.FILL -> AspectRatioFrameLayout.RESIZE_MODE_FILL
            VideoAspectMode.ZOOM -> AspectRatioFrameLayout.RESIZE_MODE_ZOOM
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
            modifier = if (isFullscreen) {
                Modifier
                    .fillMaxWidth()
                    .weight(1f)
            } else {
                Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 9f)
            }
        ) {
            AndroidView(
                factory = { ctx ->
                    PlayerView(ctx).apply {
                        player = exoPlayer
                        useController = true
                        findViewById<android.view.View>(androidx.media3.ui.R.id.exo_settings)?.visibility = android.view.View.GONE
                        subtitleView?.setFixedTextSize(
                            TypedValue.COMPLEX_UNIT_SP,
                            selectedSubtitleSize.sizeSp
                        )
                        layoutParams = ViewGroup.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            ViewGroup.LayoutParams.MATCH_PARENT
                        )
                        playerViewRef = this
                    }
                },
                modifier = Modifier.fillMaxSize()
            )

            // Top bar: Back, Title, Quality Badge, More (⋮)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.TopCenter)
                    .padding(Spacing.md),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(SurfaceDark.copy(alpha = 0.78f))
                        .border(1.dp, OutlineDark, CircleShape)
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
                    text = listOfNotNull(
                        post?.title?.takeIf { it.isNotBlank() } ?: "Memutar video",
                        currentEpTitle.takeIf { it.isNotBlank() }
                    ).joinToString(" · "),
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier
                        .weight(1f)
                        .background(SurfaceDark.copy(alpha = 0.55f), RoundedCornerShape(8.dp))
                        .padding(horizontal = Spacing.sm, vertical = 5.dp)
                )
                Spacer(modifier = Modifier.width(Spacing.xs))
                // Aspect Ratio toggle icon (Fit / Fill / Zoom)
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(SurfaceDark.copy(alpha = 0.78f))
                        .border(1.dp, OutlineDark, CircleShape)
                        .clickable {
                            selectedAspectMode = when (selectedAspectMode) {
                                VideoAspectMode.FIT -> VideoAspectMode.FILL
                                VideoAspectMode.FILL -> VideoAspectMode.ZOOM
                                VideoAspectMode.ZOOM -> VideoAspectMode.FIT
                            }
                            AppSettingsStore.updateAspectMode(selectedAspectMode.label)
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.AspectRatio,
                        contentDescription = "Rasio Layar",
                        tint = Color.White,
                        modifier = Modifier.size(19.dp)
                    )
                }
                if (!isTv) {
                    Spacer(modifier = Modifier.width(Spacing.xs))
                    // Fullscreen Landscape / Portrait toggle icon
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(if (isFullscreen) PrimaryDark else SurfaceDark.copy(alpha = 0.78f))
                            .border(1.dp, if (isFullscreen) FocusGlowIndigo else OutlineDark, CircleShape)
                            .clickable { isFullscreen = !isFullscreen },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (isFullscreen) Icons.Filled.FullscreenExit else Icons.Filled.Fullscreen,
                            contentDescription = if (isFullscreen) "Keluar Fullscreen" else "Layar Penuh",
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(Spacing.xs))
                Text(
                    text = if (selectedAudioMode == AudioMode.CINEMA) "HD • BIOSKOP" else "HD • STEREO",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White,
                    modifier = Modifier
                        .background(SurfaceDark.copy(alpha = 0.78f), RoundedCornerShape(50))
                        .border(1.dp, OutlineDark, RoundedCornerShape(50))
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                )
                Spacer(modifier = Modifier.width(Spacing.xs))
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(if (activePanelTab == PlayerPanelTab.MORE) PrimaryDark else SurfaceDark.copy(alpha = 0.78f))
                        .border(
                            1.5.dp,
                            if (activePanelTab == PlayerPanelTab.MORE) FocusGlowIndigo else OutlineDark,
                            CircleShape
                        )
                        .clickable {
                            activePanelTab = if (activePanelTab == PlayerPanelTab.MORE) null else PlayerPanelTab.MORE
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.MoreVert,
                        contentDescription = "Pengaturan Lain",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            // Quick-setting pill bar (Server, Audio, Subtitle, More ⋮)
            Row(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 52.dp, start = Spacing.md, end = Spacing.md),
                horizontalArrangement = Arrangement.spacedBy(Spacing.sm),
                verticalAlignment = Alignment.CenterVertically
            ) {
                PlayerQuickPill(
                    icon = Icons.Filled.Dns,
                    label = "Server",
                    active = activePanelTab == PlayerPanelTab.SERVER,
                    onClick = {
                        activePanelTab = if (activePanelTab == PlayerPanelTab.SERVER) null else PlayerPanelTab.SERVER
                    }
                )
                PlayerQuickPill(
                    icon = Icons.Filled.VolumeUp,
                    label = "Audio",
                    active = activePanelTab == PlayerPanelTab.AUDIO,
                    onClick = {
                        activePanelTab = if (activePanelTab == PlayerPanelTab.AUDIO) null else PlayerPanelTab.AUDIO
                    }
                )
                PlayerQuickPill(
                    icon = Icons.Filled.ClosedCaption,
                    label = "Subtitle",
                    active = activePanelTab == PlayerPanelTab.SUBTITLE,
                    onClick = {
                        activePanelTab = if (activePanelTab == PlayerPanelTab.SUBTITLE) null else PlayerPanelTab.SUBTITLE
                    }
                )
                if (isFullscreen && episodes.isNotEmpty()) {
                    PlayerQuickPill(
                        icon = Icons.Filled.List,
                        label = "Episode",
                        active = activePanelTab == PlayerPanelTab.EPISODES,
                        onClick = {
                            activePanelTab = if (activePanelTab == PlayerPanelTab.EPISODES) null else PlayerPanelTab.EPISODES
                        }
                    )
                }
                PlayerQuickPill(
                    icon = Icons.Filled.MoreVert,
                    label = "More",
                    active = activePanelTab == PlayerPanelTab.MORE,
                    onClick = {
                        activePanelTab = if (activePanelTab == PlayerPanelTab.MORE) null else PlayerPanelTab.MORE
                    }
                )
            }

            val shownError = playerError ?: error
            if (loading) {
                CircularProgressIndicator(
                    color = PrimaryDark,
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
                        color = Color.White,
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(PrimaryDark)
                            .clickable {
                                playerError = null
                                reloadKey += 1
                            }
                            .padding(horizontal = 18.dp, vertical = 8.dp)
                    )
                }
            }

            // Locked Right-Side Translucent Settings Overlay Panel
            androidx.compose.animation.AnimatedVisibility(
                visible = activePanelTab != null,
                enter = fadeIn() + slideInHorizontally { it / 2 },
                exit = fadeOut() + slideOutHorizontally { it / 2 },
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .fillMaxHeight()
                    .padding(Spacing.md)
            ) {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = SurfaceDark.copy(alpha = 0.94f),
                    shadowElevation = 18.dp,
                    modifier = Modifier
                        .widthIn(min = 270.dp, max = 330.dp)
                        .fillMaxHeight()
                        .border(1.dp, OutlineDark, RoundedCornerShape(18.dp))
                        .focusGroup()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(Spacing.md),
                        verticalArrangement = Arrangement.spacedBy(Spacing.sm)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = activePanelTab?.title ?: "Pengaturan Pemutar",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(Color.White.copy(alpha = 0.1f))
                                    .focusRequester(overlayCloseFocusRequester)
                                    .clickable { activePanelTab = null },
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Close,
                                    contentDescription = "Tutup",
                                    tint = Color.White,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }

                        if (activePanelTab == PlayerPanelTab.EPISODES) {
                            SettingsSectionTitle("Daftar Episode (${episodes.size})")
                            episodes.forEach { ep ->
                                SelectableRowItem(
                                    label = if (ep.ep.isNotBlank()) "Ep ${ep.ep} · ${ep.title}" else ep.title,
                                    selected = ep.id == currentPlayId,
                                    onClick = {
                                        currentPlayId = ep.id
                                        currentEpTitle = ep.title
                                        activePanelTab = null
                                    }
                                )
                            }
                        }

                        if (activePanelTab == PlayerPanelTab.SERVER) {
                        SettingsSectionTitle("Pilih Server")
                        SelectableRowItem(
                            label = AUTO_SERVER_LABEL,
                            selected = true,
                            onClick = { activePanelTab = null }
                        )
                        Text(
                            text = "Provider memilih server CDN terbaik secara otomatis.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 4.dp)
                        )
                        SelectableRowItem(
                            label = "Muat Ulang Stream",
                            selected = false,
                            onClick = {
                                reloadKey += 1
                                activePanelTab = null
                            }
                        )

                        }

                        if (activePanelTab == PlayerPanelTab.AUDIO) {
                        // 2. Mode Audio & Bahasa
                        SettingsSectionTitle("Mode Audio & Bahasa")
                        availableAudioTracks.forEach { track ->
                            SelectableRowItem(
                                label = track,
                                selected = track == selectedAudioTrack,
                                onClick = { selectedAudioTrack = track }
                            )
                        }
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            AudioMode.entries.forEach { mode ->
                                OptionChip(
                                    label = mode.label,
                                    selected = mode == selectedAudioMode,
                                    onClick = { selectedAudioMode = mode }
                                )
                            }
                        }

                        }

                        if (activePanelTab == PlayerPanelTab.SUBTITLE) {
                        // 3. Subtitle & Ukuran Teks Subtitle
                        SettingsSectionTitle("Subtitle")
                        availableSubtitles.forEach { sub ->
                            SelectableRowItem(
                                label = if (sub == "Off") "Off" else "$sub (Text)",
                                selected = sub == selectedSubtitle,
                                onClick = { selectedSubtitle = sub }
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Ukuran Teks Subtitle",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "Aa",
                                fontSize = selectedSubtitleSize.sizeSp.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                modifier = Modifier
                                    .background(BackgroundDark, RoundedCornerShape(6.dp))
                                    .padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            SubtitleSize.entries.forEach { size ->
                                OptionChip(
                                    label = size.label,
                                    selected = size == selectedSubtitleSize,
                                    onClick = { selectedSubtitleSize = size }
                                )
                            }
                        }

                        }

                        if (activePanelTab == PlayerPanelTab.MORE) {
                        // 4. Pengaturan Lain (⋮)
                        SettingsSectionTitle("Pengaturan Lain (⋮)")
                        Text(
                            text = "Kualitas Video",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            availableQualities.forEach { q ->
                                OptionChip(
                                    label = q,
                                    selected = q == selectedQuality,
                                    onClick = {
                                        selectedQuality = q
                                        AppSettingsStore.updateQuality(q)
                                    }
                                )
                            }
                        }

                        Text(
                            text = "Kecepatan Putar",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            availableSpeeds.forEach { spd ->
                                OptionChip(
                                    label = "${spd}x",
                                    selected = spd == selectedSpeed,
                                    onClick = { selectedSpeed = spd }
                                )
                            }
                        }

                        Text(
                            text = "Rasio Layar",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            VideoAspectMode.entries.forEach { mode ->
                                OptionChip(
                                    label = mode.label,
                                    selected = mode == selectedAspectMode,
                                    onClick = { selectedAspectMode = mode }
                                )
                            }
                        }

                        SelectableRowItem(
                            label = "Skip Intro (${if (skipIntroEnabled) "Aktif" else "Mati"})",
                            selected = skipIntroEnabled,
                            onClick = {
                                val next = !skipIntroEnabled
                                skipIntroEnabled = next
                                AppSettingsStore.updateSkipIntro(next)
                            }
                        )
                        }
                    }
                }
            }
        }

        if (!isFullscreen) {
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
                            currentEpTitle.takeIf { it.isNotBlank() }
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
                                    else SurfaceDark
                                )
                                .border(
                                    width = if (selected) 1.5.dp else 1.dp,
                                    color = if (selected) FocusGlowIndigo else OutlineDark,
                                    shape = RoundedCornerShape(12.dp)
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
                            text = "Saran Konten Serupa",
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
}

@Composable
private fun PlayerQuickPill(
    icon: ImageVector,
    label: String,
    active: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(if (active) PrimaryDark else SurfaceDark.copy(alpha = 0.85f))
            .border(1.dp, if (active) FocusGlowIndigo else OutlineDark, RoundedCornerShape(50))
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = Color.White,
            modifier = Modifier.size(16.dp)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = Color.White,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
private fun SettingsSectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold,
        color = Color.White
    )
}

@Composable
private fun SelectableRowItem(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(if (selected) PrimaryDark else Color.Transparent)
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 7.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f)
        )
        if (selected) {
            Icon(
                imageVector = Icons.Filled.Check,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(16.dp)
            )
        }
    }
}

@Composable
private fun OptionChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(if (selected) PrimaryDark else BackgroundDark)
            .border(
                width = 1.dp,
                color = if (selected) FocusGlowIndigo else OutlineDark,
                shape = RoundedCornerShape(8.dp)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 6.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
        )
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
