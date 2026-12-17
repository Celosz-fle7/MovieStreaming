package com.streaming.feature.home.data

import com.streaming.core.common.result.AppResult
import com.streaming.feature.home.presentation.HomeFeed

class HomeLocalDataSource {
    private var cached: HomeFeed? = null
    fun saveFeed(result: AppResult<HomeFeed>) {
        if (result is AppResult.Success) cached = result.data
    }
    fun getCached(): HomeFeed? = cached
}
