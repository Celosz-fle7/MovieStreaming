package com.streaming.feature.onboarding.presentation

import com.streaming.core.mvi.MviEffect
import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

data class OnboardingState(
    val loading: Boolean = false,
    val items: List<String> = emptyList(),
    val error: String? = null
) : MviState

sealed interface OnboardingIntent : MviIntent {
    data object Load : OnboardingIntent
    data object Retry : OnboardingIntent
}

sealed interface OnboardingEffect : MviEffect {
    data class Navigate(val route: String) : OnboardingEffect
    data class ShowError(val message: String) : OnboardingEffect
}
