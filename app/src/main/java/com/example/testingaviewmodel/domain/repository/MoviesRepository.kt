package com.example.testingaviewmodel.domain.repository

import com.example.testingaviewmodel.data.api.MoviesApi
import javax.inject.Inject


class MoviesRepository @Inject constructor(
    private val moviesApi: MoviesApi
) {
    suspend fun getAllMovies() = moviesApi.getAllMovies()

}