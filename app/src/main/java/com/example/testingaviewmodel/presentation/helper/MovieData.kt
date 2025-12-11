package com.example.testingaviewmodel.presentation.helper

import com.example.testingaviewmodel.data.model.MoviesItemModel

object MovieData {
    val movieList = listOf(
        MoviesItemModel(
            description = "Two imprisoned men bond over a number of years, finding solace and eventual redemption through acts of common decency.",
            director = "Frank Darabont",
            genre = listOf("Drama"),
            release_date = "1994",
            title = "The Shawshank Redemption"
        ),
        MoviesItemModel(
            description = "The aging patriarch of an organized crime dynasty transfers control of his clandestine empire to his reluctant son.",
            director = "Francis Ford Coppola",
            genre = listOf("Crime", "Drama"),
            release_date = "1972",
            title = "The Godfather"
        ),
        MoviesItemModel(
            description = "When the menace known as the Joker wreaks havoc and chaos on the people of Gotham, Batman must accept one of the greatest psychological and physical tests of his ability to fight injustice.",
            director = "Christopher Nolan",
            genre = listOf("Action", "Crime", "Drama"),
            release_date = "2008",
            title = "The Dark Knight"
        ),
        MoviesItemModel(
            description = "The lives of two mob hitmen, a boxer, a gangster and his wife, and a pair of diner bandits intertwine in four tales of violence and redemption.",
            director = "Quentin Tarantino",
            genre = listOf("Crime", "Drama"),
            release_date = "1994",
            title = "Pulp Fiction"
        ),
        MoviesItemModel(
            description = "The history of the United States from the 1950s to the '70s unfolds from the perspective of an Alabama man with an IQ of 75, whose only desire is to be reunited with his childhood sweetheart.",
            director = "Robert Zemeckis",
            genre = listOf("Drama", "Romance"),
            release_date = "1994",
            title = "Forrest Gump"
        )


    )
}