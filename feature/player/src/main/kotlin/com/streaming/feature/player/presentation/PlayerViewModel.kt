package com.streaming.feature.player.presentation

import com.streaming.core.mvi.MviViewModel

class PlayerViewModel : MviViewModel<PlayerState, PlayerIntent, PlayerEffect>(PlayerState()) {
    private val reducer = PlayerReducer()

    override fun reduce(state: PlayerState, intent: PlayerIntent): PlayerState =
        reducer.reduce(state, intent)
}
