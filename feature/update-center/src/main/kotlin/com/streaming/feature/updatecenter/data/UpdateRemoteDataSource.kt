package com.streaming.feature.updatecenter.data

class UpdateRemoteDataSource {
    suspend fun fetchVersion(): String = "1.0.0"
}
