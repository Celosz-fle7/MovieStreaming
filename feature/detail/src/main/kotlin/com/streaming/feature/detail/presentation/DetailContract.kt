package com.streaming.feature.detail.presentation

import com.streaming.core.mvi.MviEffect
import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

data class DetailState(
    val loading: Boolean = false,
    val items: List<String> = emptyList(),
    val error: String? = null
) : MviState

sealed interface DetailIntent : MviIntent {
    data object Load : DetailIntent
    data object Retry : DetailIntent
}

sealed interface DetailEffect : MviEffect {
    data class Navigate(val route: String) : DetailEffect
    data class ShowError(val message: String) : DetailEffect
}
