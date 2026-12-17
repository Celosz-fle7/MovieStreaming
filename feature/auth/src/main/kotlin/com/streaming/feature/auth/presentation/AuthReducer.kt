package com.streaming.feature.auth.presentation

class AuthReducer {
    fun reduce(state: AuthState, intent: AuthIntent): AuthState = when (intent) {
        AuthIntent.Load, AuthIntent.Retry -> state.copy(loading = true)
    }
}
