package com.streaming.feature.auth.presentation

import com.streaming.core.mvi.MviViewModel

class AuthViewModel : MviViewModel<AuthState, AuthIntent, AuthEffect>(AuthState()) {
    override fun reduce(state: AuthState, intent: AuthIntent): AuthState = when (intent) {
        AuthIntent.Load, AuthIntent.Retry -> state.copy(loading = true, error = null)
    }
}
