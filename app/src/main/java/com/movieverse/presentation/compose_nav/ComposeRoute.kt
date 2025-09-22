package com.movieverse.presentation.compose_nav

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.runtime.Composable
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.movieverse.presentation.movie_detail.MovieDetailScreen
import com.movieverse.presentation.movie_discover.MovieDiscoverScreen

@Composable
fun ComposeNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = ComposeRoute.MovieScreen().route
    ) {
        composable(
            ComposeRoute.MovieScreen().route,
            enterTransition = { fadeIn() + scaleIn() },
            exitTransition = { fadeOut() + scaleOut() }
        ) {
            MovieDiscoverScreen(
                onMovieItemClick = { id ->
                    navController.navigate(
                        ComposeRoute.MovieDetails().getArgs(id)
                    ) {
                        launchSingleTop = true
                        popUpTo(navController.graph.findStartDestination().id) { inclusive = false }
                    }
                }
            )
        }
        composable(
            ComposeRoute.MovieDetails().args,
            arguments = listOf(navArgument("movie_id") { type = NavType.IntType })
        ) {
            MovieDetailScreen(
                onMovieItemClick = {
                    navController.navigate(
                        ComposeRoute.MovieDetails().getArgs(id = it)
                    ) {
                        launchSingleTop = true
                        popUpTo(navController.graph.findStartDestination().id) { inclusive = false }
                    }
                }
            )
        }
    }
}

sealed class ComposeRoute {
    data class MovieScreen(val route: String = "Movie Screen"): ComposeRoute()
    data class MovieDetails(
        val route: String = "Movie Details", val args: String = "$route/{${"movie_id"}}"
    ): ComposeRoute() {
        fun getArgs(id: Int): String {
            return "$route/$id"
        }
    }
}
