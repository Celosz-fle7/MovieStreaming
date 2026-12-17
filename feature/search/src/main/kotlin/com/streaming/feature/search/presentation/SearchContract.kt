package com.streaming.feature.search.presentation

import com.streaming.core.mvi.MviEffect
import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

data class SearchState(
    val loading: Boolean = false,
    val items: List<String> = emptyList(),
    val error: String? = null
) : MviState

sealed interface SearchIntent : MviIntent {
    data object Load : SearchIntent
    data object Retry : SearchIntent
}

sealed interface SearchEffect : MviEffect {
    data class Navigate(val route: String) : SearchEffect
    data class ShowError(val message: String) : SearchEffect
}
