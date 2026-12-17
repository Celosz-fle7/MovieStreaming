package com.streaming.feature.livetv.presentation

import com.streaming.core.mvi.MviEffect
import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

data class LiveTvState(
    val loading: Boolean = false,
    val items: List<String> = emptyList(),
    val error: String? = null
) : MviState

sealed interface LiveTvIntent : MviIntent {
    data object Load : LiveTvIntent
    data object Retry : LiveTvIntent
}

sealed interface LiveTvEffect : MviEffect {
    data class Navigate(val route: String) : LiveTvEffect
    data class ShowError(val message: String) : LiveTvEffect
}
