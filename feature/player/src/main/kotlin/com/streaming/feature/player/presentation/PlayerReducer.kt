package com.streaming.feature.player.presentation

class PlayerReducer {
    fun reduce(state: PlayerState, intent: PlayerIntent): PlayerState = when (intent) {
        is PlayerIntent.Start -> state.copy(contentId = intent.contentId, playing = true)
        PlayerIntent.Play -> state.copy(playing = true)
        PlayerIntent.Pause -> state.copy(playing = false)
        is PlayerIntent.Seek -> state.copy(positionMs = intent.positionMs)
        is PlayerIntent.SelectQuality -> state.copy(quality = intent.quality)
        is PlayerIntent.SelectServer -> state.copy(selectedServer = intent.server)
        is PlayerIntent.SelectAudio -> state.copy(audioTrack = intent.track)
        is PlayerIntent.SelectAudioMode -> state.copy(audioMode = intent.mode)
        is PlayerIntent.SelectSubtitle -> state.copy(subtitle = intent.subtitle)
        is PlayerIntent.SelectSubtitleSize -> state.copy(subtitleSize = intent.size)
        is PlayerIntent.SelectSpeed -> state.copy(playbackSpeed = intent.speed)
        is PlayerIntent.SelectAspectMode -> state.copy(aspectMode = intent.mode)
        PlayerIntent.ToggleSkipIntro -> state.copy(skipIntroEnabled = !state.skipIntroEnabled)
        PlayerIntent.ToggleControls -> state.copy(controlsVisible = !state.controlsVisible)
        PlayerIntent.NextEpisode -> state
    }
}
