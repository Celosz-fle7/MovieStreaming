package com.streaming.feature.parentalcontrol.presentation

import com.streaming.core.mvi.MviEffect
import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

data class ParentalState(
    val loading: Boolean = false,
    val items: List<String> = emptyList(),
    val error: String? = null
) : MviState

sealed interface ParentalIntent : MviIntent {
    data object Load : ParentalIntent
    data object Retry : ParentalIntent
}

sealed interface ParentalEffect : MviEffect {
    data class Navigate(val route: String) : ParentalEffect
    data class ShowError(val message: String) : ParentalEffect
}
