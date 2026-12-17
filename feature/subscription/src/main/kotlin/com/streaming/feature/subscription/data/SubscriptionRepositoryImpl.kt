package com.streaming.feature.subscription.data

import com.streaming.core.common.result.AppResult
import com.streaming.feature.subscription.domain.SubscriptionRepository

class SubscriptionRepositoryImpl : SubscriptionRepository {
    override suspend fun loadItems(): AppResult<List<String>> =
        AppResult.Success(listOf("Sample Item 1", "Sample Item 2", "Sample Item 3"))
}
