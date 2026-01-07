package com.example.lomiere

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import com.example.lomiere.data.AppDatabase
import com.example.lomiere.databinding.ActivityFavoritesBinding
import com.example.lomiere.ui.MovieAdapter
import kotlinx.coroutines.launch

class FavoritesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFavoritesBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFavoritesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "My Favorites"

        // Destructive Migration allows Room to reset the table for version 2
        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java, "lomiere-db"
        )
            .fallbackToDestructiveMigration()
            .build()

        lifecycleScope.launch {
            // Fetching directly from DAO to avoid needing a Repository/ApiService
            val favoriteMovies = db.movieDao().getFavoriteMovies()

            val adapter = MovieAdapter(favoriteMovies)
            binding.favoritesRecyclerView.adapter = adapter
        }
    }
}