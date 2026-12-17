package com.streaming.feature.subscription.presentation

import com.streaming.core.mvi.MviViewModel

class SubscriptionViewModel : MviViewModel<SubscriptionState, SubscriptionIntent, SubscriptionEffect>(SubscriptionState()) {
    override fun reduce(state: SubscriptionState, intent: SubscriptionIntent): SubscriptionState = when (intent) {
        SubscriptionIntent.Load, SubscriptionIntent.Retry -> state.copy(loading = true, error = null)
    }
}
