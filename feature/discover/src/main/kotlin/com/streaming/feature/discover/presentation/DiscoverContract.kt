package com.streaming.feature.discover.presentation

import com.streaming.core.mvi.MviEffect
import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

data class DiscoverState(
    val loading: Boolean = false,
    val items: List<String> = emptyList(),
    val error: String? = null
) : MviState

sealed interface DiscoverIntent : MviIntent {
    data object Load : DiscoverIntent
    data object Retry : DiscoverIntent
}

sealed interface DiscoverEffect : MviEffect {
    data class Navigate(val route: String) : DiscoverEffect
    data class ShowError(val message: String) : DiscoverEffect
}
