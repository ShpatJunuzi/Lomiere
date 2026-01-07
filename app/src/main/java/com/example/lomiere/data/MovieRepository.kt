package com.example.lomiere.data

import com.example.lomiere.models.Movie
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MovieRepository(private val movieDao: MovieDao) {

    private val apiService = Retrofit.Builder()
        .baseUrl("https://api.themoviedb.org/3/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(MovieApiService::class.java)

    suspend fun getPopularMovies(apiKey: String): List<Movie> {
        return try {
            val response = apiService.getPopularMovies(apiKey)
            // This 'results' comes from the MovieResponse class in your models
            response.results
        } catch (e: Exception) {
            // Fallback to database if offline
            movieDao.getAllMovies()
        }
    }
}