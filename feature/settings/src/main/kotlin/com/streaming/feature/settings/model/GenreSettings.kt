package com.streaming.feature.settings.model

data class GenreSettings(
    val favoriteGenres: List<String> = listOf("Action", "Drama"),
    val selectedCategories: List<String> = listOf("Movies", "Series")
)