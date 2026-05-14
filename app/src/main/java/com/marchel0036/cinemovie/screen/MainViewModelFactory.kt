package com.marchel0036.cinemovie.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.marchel0036.cinemovie.database.MovieDao

class MainViewModelFactory(
    private val dao: MovieDao
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        return MainViewModel(dao) as T
    }
}