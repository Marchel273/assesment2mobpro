package com.marchel0036.cinemovie.navigation

const val KEY_ID_MOVIE = "idMovie"

sealed class Screen(val route: String) {

    data object Home :
        Screen("mainScreen")

    data object FormBaru :
        Screen("detailScreen")

    data object FormUbah :
        Screen("detailScreen/{$KEY_ID_MOVIE}") {

        fun withId(id: Long) =
            "detailScreen/$id"
    }

    data object About :
        Screen("aboutScreen")
}