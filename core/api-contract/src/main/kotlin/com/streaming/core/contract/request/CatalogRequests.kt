package com.streaming.core.contract.request

data class CatalogQueryRequest(
    val query: String? = null,
    val genre: String? = null,
    val year: Int? = null,
    val country: String? = null,
    val rating: String? = null,
    val provider: String? = null,
    val quality: String? = null,
    val sort: String? = null,
    val page: Int = 1,
    val pageSize: Int = 20
)

data class SearchRequest(
    val query: String,
    val page: Int = 1,
    val pageSize: Int = 20
)
