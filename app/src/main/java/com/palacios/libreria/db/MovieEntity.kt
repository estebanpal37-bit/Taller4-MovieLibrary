package com.palacios.libreria.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "movies")
data class MovieEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val year: Int,
    val genre: String,
    val rating: Float,
    val watched: Boolean
)

fun MovieEntity.toDomain() = com.palacios.libreria.model.Movie(
    id = id, title = title, year = year,
    genre = genre, rating = rating, watched = watched
)

fun com.palacios.libreria.model.Movie.toEntity() = MovieEntity(
    id = id, title = title, year = year,
    genre = genre, rating = rating, watched = watched
)