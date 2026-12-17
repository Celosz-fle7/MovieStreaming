package com.streaming.feature.home.data

import com.streaming.core.common.result.AppResult
import com.streaming.feature.home.domain.GetHomeFeedUseCase
import com.streaming.feature.home.presentation.HomeSection

class HomeRepositoryImpl(
    private val remote: HomeRemoteDataSource = HomeRemoteDataSource(),
    private val local: HomeLocalDataSource = HomeLocalDataSource()
) {
    suspend fun getFeed(): AppResult<List<HomeSection>> = GetHomeFeedUseCase().invoke().also {
        local.saveFeed(it)
    }
}
