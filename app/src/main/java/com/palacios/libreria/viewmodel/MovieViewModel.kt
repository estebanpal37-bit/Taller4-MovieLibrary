package com.palacios.libreria.viewmodel

import androidx.lifecycle.*
import com.palacios.libreria.model.Movie
import com.palacios.libreria.repository.MovieRepository
import kotlinx.coroutines.launch

class MovieViewModel(private val repository: MovieRepository) : ViewModel() {

    val movies: LiveData<List<Movie>> = repository.getMovies()

    private val _selectedMovie = MutableLiveData<Movie>()
    val selectedMovie: LiveData<Movie> = _selectedMovie

    fun loadMovie(id: Int) {
        repository.getMovie(id).observeForever { movie ->
            _selectedMovie.value = movie
        }
    }

    fun insert(movie: Movie) { viewModelScope.launch { repository.insert(movie) } }
    fun update(movie: Movie) { viewModelScope.launch { repository.update(movie) } }
    fun delete(movie: Movie) { viewModelScope.launch { repository.delete(movie) } }
}

class MovieViewModelFactory(private val repository: MovieRepository)
    : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return MovieViewModel(repository) as T
    }
}