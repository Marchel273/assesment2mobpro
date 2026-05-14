package com.marchel0036.cinemovie

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.marchel0036.cinemovie.navigation.SetupNavGraph
import com.marchel0036.cinemovie.ui.theme.CineMovieTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import com.marchel0036.cinemovie.database.MovieDb
import com.marchel0036.cinemovie.screen.MainViewModel
import com.marchel0036.cinemovie.screen.MainViewModelFactory

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContent {

            CineMovieTheme {

                val db = MovieDb.getInstance(applicationContext)

                val factory = MainViewModelFactory(
                    db.dao
                )

                val viewModel: MainViewModel = viewModel(
                    factory = factory
                )

                SetupNavGraph(
                    viewModel = viewModel
                )
            }
        }
    }
}