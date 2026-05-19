package com.example.lab2artspace

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var artworks: List<Artwork>

    private var currentIndex = 0

    private lateinit var artImage: ImageView
    private lateinit var titleText: TextView
    private lateinit var authorText: TextView
    private lateinit var previousButton: Button
    private lateinit var nextButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        currentIndex = savedInstanceState?.getInt("current_index") ?: 0
        setContentView(R.layout.activity_main)

        artworks = listOf(
            Artwork(
                R.drawable.photo1,
                R.string.photo1_title,
                R.string.photo1_author
            ),
            Artwork(
                R.drawable.photo2,
                R.string.photo2_title,
                R.string.photo2_author
            ),
            Artwork(
                R.drawable.photo3,
                R.string.photo3_title,
                R.string.photo3_author
            )
        )

        artImage = findViewById(R.id.artImage)
        titleText = findViewById(R.id.titleText)
        authorText = findViewById(R.id.authorText)
        previousButton = findViewById(R.id.previousButton)
        nextButton = findViewById(R.id.nextButton)

        updateArtwork()

        previousButton.setOnClickListener {

            if (currentIndex > 0) {

                currentIndex--

                updateArtwork()
            }
        }

        nextButton.setOnClickListener {

            if (currentIndex < artworks.lastIndex) {

                currentIndex++

                updateArtwork()
            }
        }
    }

    private fun updateArtwork() {

        val artwork = artworks[currentIndex]

        artImage.setImageResource(artwork.imageResId)

        titleText.setText(artwork.titleResId)

        authorText.setText(artwork.authorResId)

        previousButton.isEnabled = currentIndex > 0

        nextButton.isEnabled = currentIndex < artworks.lastIndex
    }

    override fun onSaveInstanceState(outState: Bundle) {

        super.onSaveInstanceState(outState)

        outState.putInt("current_index", currentIndex)
    }
}