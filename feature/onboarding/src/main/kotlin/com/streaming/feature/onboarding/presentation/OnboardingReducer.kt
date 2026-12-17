package com.streaming.feature.onboarding.presentation

class OnboardingReducer {
    fun reduce(state: OnboardingState, intent: OnboardingIntent): OnboardingState = when (intent) {
        OnboardingIntent.Load, OnboardingIntent.Retry -> state.copy(loading = true)
    }
}
