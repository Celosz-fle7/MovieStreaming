package com.streaming.feature.settings.model

data class FilterSettings(
    val genres: List<String> = emptyList(),
    val yearFrom: Int? = null,
    val yearTo: Int? = null,
    val countries: List<String> = emptyList(),
    val minimumRating: Double? = null,
    val providers: List<String> = emptyList(),
    val qualities: List<String> = emptyList(),
    val sortBy: String = "popularity"
)