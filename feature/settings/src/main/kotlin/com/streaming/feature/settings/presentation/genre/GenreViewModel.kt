package com.streaming.feature.settings.presentation.genre

import com.streaming.core.mvi.MviViewModel

class GenreViewModel : MviViewModel<GenreState, GenreIntent, com.streaming.core.mvi.MviEffect>(GenreState()) {
    override fun reduce(state: GenreState, intent: GenreIntent): GenreState = when (intent) {
        is GenreIntent.Toggle -> state.copy(values = state.values + (intent.key to intent.value))
    }
}
