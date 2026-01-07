package com.example.lomiere.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.lomiere.databinding.ItemMovieBinding
import com.example.lomiere.models.Movie // Ensure this package is correct!

class MovieAdapter(private var movies: List<Movie>) : RecyclerView.Adapter<MovieAdapter.MovieViewHolder>() {

    // If 'ItemMovieBinding' is red, go to Build > Clean Project
    class MovieViewHolder(val binding: ItemMovieBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val binding = ItemMovieBinding.inflate(layoutInflater, parent, false)
        return MovieViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
        val movie = movies[position]

        // These IDs MUST match the XML IDs in item_movie.xml
        holder.binding.tvMovieTitle.text = movie.title

        // This requires 'implementation("io.coil-kt:coil:2.4.0")' in build.gradle
        holder.binding.ivMoviePoster.load("https://image.tmdb.org/t/p/w500${movie.posterPath}") {
            crossfade(true)
            placeholder(android.R.drawable.ic_menu_gallery)
        }
    }

    override fun getItemCount(): Int = movies.size

    fun updateMovies(newMovies: List<Movie>) {
        this.movies = newMovies
        notifyDataSetChanged()
    }
}