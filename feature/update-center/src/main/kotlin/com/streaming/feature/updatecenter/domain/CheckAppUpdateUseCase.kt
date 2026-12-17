package com.streaming.feature.updatecenter.domain

import com.streaming.feature.updatecenter.data.UpdateRepositoryImpl
import com.streaming.feature.updatecenter.presentation.VersionInfo

class CheckAppUpdateUseCase(
    private val repository: UpdateRepositoryImpl = UpdateRepositoryImpl()
) {
    suspend operator fun invoke(): VersionInfo? = repository.fetchLatest()
}
