package com.marchel0036.cinemovie.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.marchel0036.cinemovie.screen.AboutScreen
import com.marchel0036.cinemovie.screen.DetailScreen
import com.marchel0036.cinemovie.screen.MainScreen
import com.marchel0036.cinemovie.screen.MainViewModel

@Composable
fun SetupNavGraph(viewModel: MainViewModel) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {

        composable(
            route = Screen.Home.route
        ) {
            // PERUBAHAN: pass viewModel ke MainScreen
            MainScreen(
                navController = navController,
                viewModel = viewModel
            )
        }

        composable(
            route = Screen.FormBaru.route
        ) {
            DetailScreen(
                navController = navController,
                viewModel = viewModel
            )
        }

        composable(
            route = Screen.FormUbah.route,
            arguments = listOf(
                navArgument(KEY_ID_MOVIE) {
                    type = NavType.LongType
                }
            )
        ) {
            val id = it.arguments?.getLong(KEY_ID_MOVIE)

            DetailScreen(
                navController = navController,
                viewModel = viewModel,
                id = id
            )
        }

        composable(
            route = Screen.About.route
        ) {
            AboutScreen(navController)
        }
    }
}