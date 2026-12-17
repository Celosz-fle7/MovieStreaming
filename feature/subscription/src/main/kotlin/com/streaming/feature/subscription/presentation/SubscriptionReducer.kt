package com.streaming.feature.subscription.presentation

class SubscriptionReducer {
    fun reduce(state: SubscriptionState, intent: SubscriptionIntent): SubscriptionState = when (intent) {
        SubscriptionIntent.Load, SubscriptionIntent.Retry -> state.copy(loading = true)
    }
}
