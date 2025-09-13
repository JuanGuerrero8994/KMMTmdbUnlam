package com.example.tmdbunlamkmm.android.presentation.navigation

import FavouriteScreen
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.navArgument
import com.example.tmdbunlamkmm.android.presentation.base.LoadingType
import com.example.tmdbunlamkmm.android.presentation.base.ResourceStateHandler
import com.example.tmdbunlamkmm.android.presentation.components.scaffold.BottomNavScreen
import com.example.tmdbunlamkmm.android.presentation.components.scaffold.ScaffoldComponent
import com.example.tmdbunlamkmm.android.presentation.screen.account.AccountScreen
import com.example.tmdbunlamkmm.android.presentation.screen.episode.SeasonDetailView
import com.example.tmdbunlamkmm.android.presentation.screen.personDetail.PersonDetailScreen
import com.example.tmdbunlamkmm.android.presentation.screen.home.HomeScreen
import com.example.tmdbunlamkmm.android.presentation.screen.movie.MovieViewModel
import com.example.tmdbunlamkmm.android.presentation.screen.movieDetail.MovieDetailScreen
import com.example.tmdbunlamkmm.android.presentation.screen.tvShowDetial.TVShowDetailView
import com.example.tmdbunlamkmm.android.presentation.screen.tvShowTopRated.TVShowViewModel
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.annotation.KoinExperimentalAPI

@OptIn(KoinExperimentalAPI::class)
@Composable
fun NavGraph(navController: NavHostController) {
    val movieViewModel: MovieViewModel = koinViewModel()
    val tvShowViewModel: TVShowViewModel = koinViewModel()

    ScaffoldComponent(navController, title = "Netflix") {
        NavHost(navController = navController, startDestination = Destinations.HomeScreen.route) {
            // Rutas simples

            //HOME
            addBottomNavRoute(navController, BottomNavScreen.Home.route) {
                HomeScreen(
                    it,
                    movieViewModel,
                    tvShowViewModel
                )
            }

            //FAVOURITE
            addBottomNavRoute(navController, BottomNavScreen.Favourite.route) { FavouriteScreen(navController) }

            //ACCOUNT
            addBottomNavRoute(navController, BottomNavScreen.Account.route) { AccountScreen(it) }

            //MOVIE DETAIL
            addRouteWithArgs(
                navController = navController,
                route = Destinations.MovieDetailScreen.route,
                arguments = listOf(
                    navArgument("movieId") { type = NavType.IntType }
                )
            ) { _, backStackEntry ->

                val movieId = backStackEntry.arguments?.getInt("movieId") ?: 0
                MovieDetailScreen(movieId = movieId, movieViewModel, navController = navController)
            }


            //PERSON DETAIL SCREEN
            addRouteWithArgs(
                navController = navController,
                route = Destinations.PersonDetailScreen.route,
                arguments = listOf(navArgument("personId") { type = NavType.IntType })
            ) { _, backStackEntry ->

                val personId = backStackEntry.arguments?.getInt("personId") ?: 0

                PersonDetailScreen(
                    personId = personId,
                    navController = navController,
                    movieViewModel = movieViewModel
                )
            }


            // TV SHOW DETAIL
            addRouteWithArgs(
                navController = navController,
                route = Destinations.TVShowDetailScreen.route,
                arguments = listOf(navArgument("tvId") { type = NavType.IntType })
            ) { navController, backStackEntry ->

                val tvId = backStackEntry.arguments?.getInt("tvId") ?: 0
                val tvShowState = tvShowViewModel.tvShowDetailState.collectAsState()

                LaunchedEffect(Unit) {   // Disparamos la fetch
                    tvShowViewModel.fetchTVShowDetail(tvId)
                }

                ResourceStateHandler(
                    resource = tvShowState.value,
                    loadingType = LoadingType.Detail,
                    successContent = { tvShow ->
                        TVShowDetailView(tvShow = tvShow, navController = navController)
                    }
                )


            }

            // SEASON DETAIL
            addRouteWithArgs(
                navController = navController,
                route = Destinations.SeasonDetailScreen.route,
                arguments = listOf(
                    navArgument("tvId") { type = NavType.IntType },
                    navArgument("seasonNumber") { type = NavType.IntType }
                )
            ) { _, backStackEntry ->

                val tvId = backStackEntry.arguments?.getInt("tvId") ?: 0
                val seasonNumber = backStackEntry.arguments?.getInt("seasonNumber") ?: 1
                val seasonState = tvShowViewModel.seasonDetailState.collectAsState()

                LaunchedEffect(Unit) {
                    tvShowViewModel.fetchSeasonDetail(tvId, seasonNumber)
                }

                ResourceStateHandler(
                    resource = seasonState.value,
                    loadingType = LoadingType.Detail,
                    successContent = { episodes ->
                        SeasonDetailView(episodes = episodes)
                    }
                )

            }
        }
    }
}
