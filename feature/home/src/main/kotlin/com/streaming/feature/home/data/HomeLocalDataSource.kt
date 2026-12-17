package com.streaming.feature.home.data

import com.streaming.core.common.result.AppResult
import com.streaming.feature.home.presentation.HomeSection

class HomeLocalDataSource {
    private var cached: List<HomeSection> = emptyList()
    fun saveFeed(result: AppResult<List<HomeSection>>) {
        if (result is AppResult.Success) cached = result.data
    }
    fun getCached(): List<HomeSection> = cached
}
