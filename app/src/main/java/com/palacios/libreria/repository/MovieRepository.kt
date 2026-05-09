package com.palacios.libreria.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.map
import com.palacios.libreria.db.MovieDao
import com.palacios.libreria.db.MovieEntity
import com.palacios.libreria.db.toDomain
import com.palacios.libreria.db.toEntity
import com.palacios.libreria.model.Movie

class MovieRepository(private val dao: MovieDao) {

    fun getMovies(): LiveData<List<Movie>> {
        return dao.getAllMovies().map { list -> list.map { it.toDomain() } }
    }

    fun getMovie(id: Int): LiveData<Movie?> {
        return dao.getMovieById(id).map { entity: MovieEntity? -> entity?.toDomain() }
    }

    suspend fun insert(movie: Movie) { dao.insert(movie.toEntity()) }
    suspend fun update(movie: Movie) { dao.update(movie.toEntity()) }
    suspend fun delete(movie: Movie) { dao.delete(movie.toEntity()) }
}