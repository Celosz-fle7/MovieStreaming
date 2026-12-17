package com.streaming.feature.catalog.presentation

import com.streaming.core.mvi.MviEffect
import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

data class CatalogState(
    val loading: Boolean = false,
    val items: List<String> = emptyList(),
    val error: String? = null
) : MviState

sealed interface CatalogIntent : MviIntent {
    data object Load : CatalogIntent
    data object Retry : CatalogIntent
}

sealed interface CatalogEffect : MviEffect {
    data class Navigate(val route: String) : CatalogEffect
    data class ShowError(val message: String) : CatalogEffect
}
