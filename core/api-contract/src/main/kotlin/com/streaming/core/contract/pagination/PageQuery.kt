package com.streaming.core.contract.pagination

data class PageQuery(
    val page: Int = 1,
    val pageSize: Int = 20,
    val cursor: String? = null
)
