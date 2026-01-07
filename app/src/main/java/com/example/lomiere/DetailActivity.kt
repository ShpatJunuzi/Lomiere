package com.example.lomiere

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import coil.load
import com.example.lomiere.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Retrieve data from the Intent
        val title = intent.getStringExtra("title")
        val overview = intent.getStringExtra("overview")
        val poster = intent.getStringExtra("poster")

        // 2. Display data in UI
        binding.detailTitle.text = title
        binding.detailOverview.text = overview
        binding.detailPoster.load("https://image.tmdb.org/t/p/w500$poster")

        // 3. Implement Implicit Intent (Sharing Feature)
        // This fulfills the "Implicit Intents" project requirement
        binding.btnShare.setOnClickListener {
            val shareText = "Check out this movie: $title\n\n$overview"

            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_SUBJECT, "Movie Recommendation: $title")
                putExtra(Intent.EXTRA_TEXT, shareText)
            }

            // Creates the "Share via..." popup
            startActivity(Intent.createChooser(shareIntent, "Share Movie via"))
        }
    }
}