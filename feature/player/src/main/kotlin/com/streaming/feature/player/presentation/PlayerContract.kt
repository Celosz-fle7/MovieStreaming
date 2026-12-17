package com.streaming.feature.player.presentation

import com.streaming.core.mvi.MviEffect
import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

data class PlayerState(
    val contentId: String = "",
    val playing: Boolean = false,
    val positionMs: Long = 0L,
    val durationMs: Long = 100_000L,
    val quality: String = "auto",
    val audioTrack: String = "Default",
    val subtitle: String = "Off",
    val controlsVisible: Boolean = true,
    val error: String? = null
) : MviState

sealed interface PlayerIntent : MviIntent {
    data class Start(val contentId: String) : PlayerIntent
    data object Play : PlayerIntent
    data object Pause : PlayerIntent
    data class Seek(val positionMs: Long) : PlayerIntent
    data class SelectQuality(val quality: String) : PlayerIntent
    data class SelectAudio(val track: String) : PlayerIntent
    data class SelectSubtitle(val subtitle: String) : PlayerIntent
    data object ToggleControls : PlayerIntent
    data object NextEpisode : PlayerIntent
}

sealed interface PlayerEffect : MviEffect {
    data object PlaybackEnded : PlayerEffect
    data class Error(val message: String) : PlayerEffect
}
