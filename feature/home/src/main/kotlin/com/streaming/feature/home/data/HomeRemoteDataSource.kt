package com.streaming.feature.home.data

import com.streaming.feature.home.presentation.HomeSection

class HomeRemoteDataSource {
    suspend fun fetchFeed(): List<HomeSection> = emptyList()
}
