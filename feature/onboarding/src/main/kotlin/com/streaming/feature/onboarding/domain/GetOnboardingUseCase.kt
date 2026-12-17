package com.streaming.feature.onboarding.domain

import com.streaming.core.common.result.AppResult

class GetOnboardingUseCase(
    private val repository: OnboardingRepository
) {
    suspend operator fun invoke(): AppResult<List<String>> = repository.loadItems()
}

interface OnboardingRepository {
    suspend fun loadItems(): AppResult<List<String>>
}
