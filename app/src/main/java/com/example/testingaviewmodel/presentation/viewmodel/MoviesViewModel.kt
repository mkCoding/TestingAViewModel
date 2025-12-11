package com.example.testingaviewmodel.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.testingaviewmodel.data.model.MoviesItemModel
import com.example.testingaviewmodel.domain.repository.MoviesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MoviesViewModel @Inject constructor(
    private val moviesRepository: MoviesRepository
) : ViewModel(){
    // create variables to pass to ui
    private val _movieState = MutableStateFlow<MoviesState>(MoviesState.Loading)
    val movieState:StateFlow<MoviesState> = _movieState

    init {
        loadMovieData()
    }
    // load movie data
    fun loadMovieData(){
        _movieState.value = MoviesState.Loading
        viewModelScope.launch {
            try {
                // grab data and put in variable
                val data = moviesRepository.getAllMovies()
                _movieState.value = MoviesState.Success(data)

            }catch (e:Exception){
                _movieState.value = MoviesState.Error("${e.message}")
            }
        }

    }

}

sealed class MoviesState{
    // loading, success, error
    object Loading: MoviesState()
    data class Success(val moviesData:List<MoviesItemModel>):MoviesState()
    data class Error(val message:String): MoviesState()

}