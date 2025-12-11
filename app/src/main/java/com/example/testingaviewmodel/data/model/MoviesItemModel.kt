package com.example.testingaviewmodel.data.model

data class MoviesItemModel(
    val description: String? = "",
    val director: String? = "",
    val genre: List<String?>? = listOf(),
    val release_date: String? = "",
    val title: String? = ""
)