package com.streaming.feature.subscription.domain

import com.streaming.core.common.result.AppResult

class GetSubscriptionUseCase(
    private val repository: SubscriptionRepository
) {
    suspend operator fun invoke(): AppResult<List<String>> = repository.loadItems()
}

interface SubscriptionRepository {
    suspend fun loadItems(): AppResult<List<String>>
}
