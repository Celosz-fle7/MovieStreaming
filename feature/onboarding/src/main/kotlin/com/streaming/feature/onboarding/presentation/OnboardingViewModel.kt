package com.streaming.feature.onboarding.presentation

import com.streaming.core.mvi.MviViewModel

class OnboardingViewModel : MviViewModel<OnboardingState, OnboardingIntent, OnboardingEffect>(OnboardingState()) {
    override fun reduce(state: OnboardingState, intent: OnboardingIntent): OnboardingState = when (intent) {
        OnboardingIntent.Load, OnboardingIntent.Retry -> state.copy(loading = true, error = null)
    }
}
