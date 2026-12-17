package com.streaming.feature.mylist.domain

import com.streaming.core.common.result.AppResult

class GetMyListUseCase(
    private val repository: MyListRepository
) {
    suspend operator fun invoke(): AppResult<List<String>> = repository.loadItems()
}

interface MyListRepository {
    suspend fun loadItems(): AppResult<List<String>>
}
