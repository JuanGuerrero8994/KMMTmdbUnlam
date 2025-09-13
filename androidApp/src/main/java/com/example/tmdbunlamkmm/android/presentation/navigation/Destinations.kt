package com.example.tmdbunlamkmm.android.presentation.navigation

sealed class Destinations(val route: String) {

    // SPLASH
    data object SplashScreen : Destinations("splashScreen")

    // HOME
    data object HomeScreen : Destinations("homeScreen")


    // MOVIE DETAIL
    data object MovieDetailScreen : Destinations("movieDetailScreen/{movieId}") {
        fun createRoute(movieId: Int): String = "movieDetailScreen/$movieId"
    }

    // PERSON DETAIL
    data object PersonDetailScreen : Destinations("personDetailScreen/{personId}") {
        fun createRoute(personId: Int): String = "personDetailScreen/$personId"
    }

    // TV SHOW DETAIL
    data object TVShowDetailScreen : Destinations("tvShowDetail/{tvId}") {
        fun createRoute(tvId: Int) = "tvShowDetail/$tvId"
    }

    // SEASON DETAIL
    data object SeasonDetailScreen : Destinations("seasonDetail/{tvId}/{seasonNumber}") {
        fun createRoute(tvId: Int, seasonNumber: Int) = "seasonDetail/$tvId/$seasonNumber"
    }

}
