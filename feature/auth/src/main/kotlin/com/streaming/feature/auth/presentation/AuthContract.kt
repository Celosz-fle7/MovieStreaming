package com.streaming.feature.auth.presentation

import com.streaming.core.mvi.MviEffect
import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

data class AuthState(
    val loading: Boolean = false,
    val items: List<String> = emptyList(),
    val error: String? = null
) : MviState

sealed interface AuthIntent : MviIntent {
    data object Load : AuthIntent
    data object Retry : AuthIntent
}

sealed interface AuthEffect : MviEffect {
    data class Navigate(val route: String) : AuthEffect
    data class ShowError(val message: String) : AuthEffect
}
