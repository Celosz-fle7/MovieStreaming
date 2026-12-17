package com.streaming.feature.mylist.data

import com.streaming.core.common.result.AppResult
import com.streaming.feature.mylist.domain.MyListRepository

class MyListRepositoryImpl : MyListRepository {
    override suspend fun loadItems(): AppResult<List<String>> =
        AppResult.Success(listOf("Sample Item 1", "Sample Item 2", "Sample Item 3"))
}
