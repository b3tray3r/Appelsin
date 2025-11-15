package com.example.appelsin.ui

import GlideListener
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.ProgressBar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.example.appelsin.R
import com.example.appelsin.data.GetImageDataRepositoryImpl
import com.example.appelsin.domain.LoadDogImageUseCase
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var imageView: ImageView
    private lateinit var redButton: Button
    private lateinit var greenButton: Button
    private lateinit var progressBar: ProgressBar
    private val loadDogImageUseCase = LoadDogImageUseCase(GetImageDataRepositoryImpl())



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        imageView = findViewById<ImageView>(R.id.main_img)
        redButton = findViewById<Button>(R.id.red_button)
        greenButton = findViewById<Button>(R.id.green_button)
        progressBar = findViewById<ProgressBar>(R.id.loading_bar)
        redButton.setOnClickListener {
            loadImage()
        }
        greenButton.setOnClickListener {
            loadImage()
        }
        loadImage()
        }

    private fun loadImage() {
        lifecycleScope.launch {
            val imageUrl = loadDogImageUseCase.loadDogImageUrl()

            if (imageUrl != null) {
                Glide.with(this@MainActivity)
                    .load(imageUrl)
                    .listener(
                        GlideListener { progressBar.visibility = View.INVISIBLE }
                    )
                    .into(imageView)
            }
        }
    }
}