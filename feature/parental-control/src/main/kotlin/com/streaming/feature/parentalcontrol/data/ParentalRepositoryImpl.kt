package com.streaming.feature.parentalcontrol.data

import com.streaming.core.common.result.AppResult
import com.streaming.feature.parentalcontrol.domain.ParentalRepository

class ParentalRepositoryImpl : ParentalRepository {
    override suspend fun loadItems(): AppResult<List<String>> =
        AppResult.Success(listOf("Sample Item 1", "Sample Item 2", "Sample Item 3"))
}
