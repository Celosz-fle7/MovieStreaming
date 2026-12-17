package com.streaming.feature.subscription.presentation

import com.streaming.core.mvi.MviEffect
import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

data class SubscriptionState(
    val loading: Boolean = false,
    val items: List<String> = emptyList(),
    val error: String? = null
) : MviState

sealed interface SubscriptionIntent : MviIntent {
    data object Load : SubscriptionIntent
    data object Retry : SubscriptionIntent
}

sealed interface SubscriptionEffect : MviEffect {
    data class Navigate(val route: String) : SubscriptionEffect
    data class ShowError(val message: String) : SubscriptionEffect
}
