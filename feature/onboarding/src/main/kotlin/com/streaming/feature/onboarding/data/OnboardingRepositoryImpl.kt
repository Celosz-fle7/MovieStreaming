package com.streaming.feature.onboarding.data

import com.streaming.core.common.result.AppResult
import com.streaming.feature.onboarding.domain.OnboardingRepository

class OnboardingRepositoryImpl : OnboardingRepository {
    override suspend fun loadItems(): AppResult<List<String>> =
        AppResult.Success(listOf("Sample Item 1", "Sample Item 2", "Sample Item 3"))
}
