package com.example.testingaviewmodel.data.api

import com.example.testingaviewmodel.data.model.MoviesItemModel
import retrofit2.http.GET


interface MoviesApi {
    @GET(ApiDetails.ENDPOINT_MOVIES)
    suspend fun getAllMovies(): List<MoviesItemModel>
}