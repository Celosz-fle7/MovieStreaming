package com.streaming.feature.updatecenter.data

import com.streaming.feature.updatecenter.presentation.VersionInfo

class UpdateRepositoryImpl {
    suspend fun fetchLatest(): VersionInfo = VersionInfo()
}
