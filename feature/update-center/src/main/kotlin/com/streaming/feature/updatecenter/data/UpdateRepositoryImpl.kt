package com.streaming.feature.updatecenter.data

import com.streaming.feature.updatecenter.presentation.VersionInfo

class UpdateRepositoryImpl(
    private val remote: UpdateRemoteDataSource = UpdateRemoteDataSource()
) {
    suspend fun fetchLatest(): VersionInfo? = remote.fetchLatest()
}
