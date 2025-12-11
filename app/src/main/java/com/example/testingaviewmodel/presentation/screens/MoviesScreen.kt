package com.example.testingaviewmodel.presentation.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.testingaviewmodel.data.model.MoviesItemModel
import com.example.testingaviewmodel.presentation.helper.MovieData
import com.example.testingaviewmodel.presentation.viewmodel.MoviesState

@Composable
fun MoviesScreen(
    moviesState: MoviesState
) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        when(moviesState){
            is MoviesState.Loading -> {
                CircularProgressIndicator()
            }
            is MoviesState.Success -> {
                val movieList = moviesState.moviesData

                LazyColumn() {
                    items(movieList){item ->
                        Text("${item.title}", fontSize = 30.sp)
                    }
                }
            }
            is MoviesState.Error -> {
                Text("${moviesState.message}")
            }
        }

    }

}

@Preview(showBackground = true)
@Composable
fun MoviesScreenPreview() {
    MoviesScreen(
        moviesState = MoviesState.Success(
            MovieData.movieList
        )
    )
}