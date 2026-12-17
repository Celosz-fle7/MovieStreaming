package com.streaming.feature.player.presentation

import com.streaming.core.mvi.MviViewModel

class PlayerViewModel : MviViewModel<PlayerState, PlayerIntent, PlayerEffect>(PlayerState()) {
    override fun reduce(state: PlayerState, intent: PlayerIntent): PlayerState = when (intent) {
        is PlayerIntent.Start -> state.copy(contentId = intent.contentId, playing = true)
        PlayerIntent.Play -> state.copy(playing = true)
        PlayerIntent.Pause -> state.copy(playing = false)
        is PlayerIntent.Seek -> state.copy(positionMs = intent.positionMs)
        is PlayerIntent.SelectQuality -> state.copy(quality = intent.quality)
        is PlayerIntent.SelectAudio -> state.copy(audioTrack = intent.track)
        is PlayerIntent.SelectSubtitle -> state.copy(subtitle = intent.subtitle)
        PlayerIntent.ToggleControls -> state.copy(controlsVisible = !state.controlsVisible)
        PlayerIntent.NextEpisode -> state
    }
}
