package com.streaming.feature.subscription.di

import com.streaming.feature.subscription.data.SubscriptionRepositoryImpl
import com.streaming.feature.subscription.domain.SubscriptionRepository

object SubscriptionModule {
    fun provideRepository(): SubscriptionRepository = SubscriptionRepositoryImpl()
}
