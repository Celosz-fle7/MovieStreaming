package com.streaming.feature.player.presentation

import com.streaming.core.mvi.MviEffect
import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

enum class AudioMode(val label: String) {
    STEREO("Stereo"),
    CINEMA("Mode Bioskop"),
    VOICE_BOOST("Voice Boost")
}

enum class SubtitleSize(val label: String, val sizeSp: Float) {
    SMALL("Kecil", 14f),
    MEDIUM("Sedang", 18f),
    LARGE("Besar", 22f),
    XL("XL", 26f)
}

enum class VideoAspectMode(val label: String) {
    FIT("Fit"),
    FILL("Fill"),
    ZOOM("Zoom")
}

data class PlayerState(
    val contentId: String = "",
    val playing: Boolean = false,
    val positionMs: Long = 0L,
    val durationMs: Long = 100_000L,
    val quality: String = "Auto",
    val selectedServer: String = "Server 1 (Cepat)",
    val audioTrack: String = "Bahasa Indonesia",
    val audioMode: AudioMode = AudioMode.CINEMA,
    val subtitle: String = "Bahasa Indonesia",
    val subtitleSize: SubtitleSize = SubtitleSize.MEDIUM,
    val playbackSpeed: Float = 1.0f,
    val aspectMode: VideoAspectMode = VideoAspectMode.FIT,
    val skipIntroEnabled: Boolean = true,
    val controlsVisible: Boolean = true,
    val error: String? = null
) : MviState

sealed interface PlayerIntent : MviIntent {
    data class Start(val contentId: String) : PlayerIntent
    data object Play : PlayerIntent
    data object Pause : PlayerIntent
    data class Seek(val positionMs: Long) : PlayerIntent
    data class SelectQuality(val quality: String) : PlayerIntent
    data class SelectServer(val server: String) : PlayerIntent
    data class SelectAudio(val track: String) : PlayerIntent
    data class SelectAudioMode(val mode: AudioMode) : PlayerIntent
    data class SelectSubtitle(val subtitle: String) : PlayerIntent
    data class SelectSubtitleSize(val size: SubtitleSize) : PlayerIntent
    data class SelectSpeed(val speed: Float) : PlayerIntent
    data class SelectAspectMode(val mode: VideoAspectMode) : PlayerIntent
    data object ToggleSkipIntro : PlayerIntent
    data object ToggleControls : PlayerIntent
    data object NextEpisode : PlayerIntent
}

sealed interface PlayerEffect : MviEffect {
    data object PlaybackEnded : PlayerEffect
    data class Error(val message: String) : PlayerEffect
}
