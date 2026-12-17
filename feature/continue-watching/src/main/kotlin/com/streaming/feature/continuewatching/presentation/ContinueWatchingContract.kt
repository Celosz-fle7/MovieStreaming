package com.streaming.feature.continuewatching.presentation

import com.streaming.core.mvi.MviEffect
import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

data class ContinueWatchingState(
    val loading: Boolean = false,
    val items: List<String> = emptyList(),
    val error: String? = null
) : MviState

sealed interface ContinueWatchingIntent : MviIntent {
    data object Load : ContinueWatchingIntent
    data object Retry : ContinueWatchingIntent
}

sealed interface ContinueWatchingEffect : MviEffect {
    data class Navigate(val route: String) : ContinueWatchingEffect
    data class ShowError(val message: String) : ContinueWatchingEffect
}
