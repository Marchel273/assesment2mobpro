package com.marchel0036.cinemovie.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.marchel0036.cinemovie.database.MovieDao
import com.marchel0036.cinemovie.model.Movie
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel(
    private val dao: MovieDao
) : ViewModel() {

    private val _data = MutableStateFlow<List<Movie>>(emptyList())

    val data: StateFlow<List<Movie>> = _data.asStateFlow()

    init {

        viewModelScope.launch {

            dao.getMovie().collect {

                _data.value = it
            }
        }
    }

    fun insert(
        title: String,
        genre: String,
        rating: String,
        imageResId: Int
    ) {

        val movie = Movie(
            title = title,
            genre = genre,
            rating = rating,
            imageResId = imageResId
        )

        viewModelScope.launch {

            dao.insert(movie)
        }
    }

    fun update(movie: Movie) {

        viewModelScope.launch {

            dao.update(movie)
        }
    }

    fun deleteById(id: Long) {

        viewModelScope.launch {

            dao.deleteById(id)
        }
    }

    suspend fun getMovieById(id: Long): Movie? {

        return dao.getMovieById(id)
    }
}