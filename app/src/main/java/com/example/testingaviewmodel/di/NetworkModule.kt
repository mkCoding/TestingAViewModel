package com.example.testingaviewmodel.di

import com.example.testingaviewmodel.data.api.ApiDetails
import com.example.testingaviewmodel.data.api.MoviesApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
class NetworkModule {

    // provides retrofit
    @Provides
    @Singleton
    fun providesRetrofit(): Retrofit = Retrofit.Builder()
        .baseUrl(ApiDetails.BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()


    //provides Movies api
    @Provides
    @Singleton
    fun providesMoviesAPI(retrofit: Retrofit): MoviesApi{
        return retrofit.create(MoviesApi::class.java)
    }


}