package com.example.lomiere.viewmodel2

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lomiere.data.MovieRepository
import com.example.lomiere.models.Movie
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MovieViewModel(private val repository: MovieRepository) : ViewModel() {

    private val _movieList = MutableStateFlow<List<Movie>>(emptyList())
    val movieList: StateFlow<List<Movie>> = _movieList.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    fun fetchPopularMovies(apiKey: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val movies = repository.getPopularMovies(apiKey)
                _movieList.value = movies
            } catch (e: Exception) {
                // Error handling
            } finally {
                _isLoading.value = false
            }
        }
    }
}