package com.marchel0036.cinemovie.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.marchel0036.cinemovie.model.Movie
import kotlinx.coroutines.flow.Flow

@Dao
interface MovieDao {

    @Insert
    suspend fun insert(movie: Movie)

    @Update
    suspend fun update(movie: Movie)

    @Query("SELECT * FROM movie ORDER BY id DESC")
    fun getMovie(): Flow<List<Movie>>

    @Query("SELECT * FROM movie WHERE id = :id")
    suspend fun getMovieById(id: Long): Movie?

    @Query("DELETE FROM movie WHERE id = :id")
    suspend fun deleteById(id: Long)
}