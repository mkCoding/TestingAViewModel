package com.example.testingaviewmodel.presentation.viewmodel

import com.example.testingaviewmodel.MainDispatcherRule
import com.example.testingaviewmodel.domain.repository.MoviesRepository
import com.example.testingaviewmodel.presentation.helper.MovieData
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mockito
import org.mockito.kotlin.whenever


class MoviesViewModelTest {
    private val testDispatcher = StandardTestDispatcher()
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule(testDispatcher)

    // Create data members for repo and viewModel
    private lateinit var moviesRepo: MoviesRepository
    private lateinit var moviesViewModel: MoviesViewModel

    @Before
    fun setUp(){
        moviesRepo = Mockito.mock()
        moviesViewModel = MoviesViewModel(moviesRepo)
    }


    @Test
    fun loadMovieData_ReturnsLoading()= runTest {
        // Arrange
        whenever(moviesRepo.getAllMovies()).thenReturn(emptyList())

        //Act - call the method from viewmodel
        moviesViewModel.loadMovieData()
        // we want to check state before coroutine finishes
        // no  advanceUntilIdle()

        // Assert
        assertEquals(MoviesState.Loading, moviesViewModel.movieState.value)
    }

    @Test
    fun loadMovieData_ReturnsSuccess()= runTest {
        // Arrange
        val successfulMovieList = MovieData.movieList
        whenever(moviesRepo.getAllMovies()).thenReturn(successfulMovieList)

        //Act - call the method from viewmodel
        moviesViewModel.loadMovieData()
        advanceUntilIdle()

        // Assert
        assertEquals(MoviesState.Success(successfulMovieList), moviesViewModel.movieState.value)
    }

    @Test
    fun loadMovieData_ReturnsError()= runTest {
        // Arrange
        val exception = RuntimeException("network error")
        whenever(moviesRepo.getAllMovies()).thenThrow(exception)

        //Act - call the method from viewmodel
        moviesViewModel.loadMovieData()
        advanceUntilIdle()

        // Assert
        assertEquals(MoviesState.Error("network error"), moviesViewModel.movieState.value)
    }
}