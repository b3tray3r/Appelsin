package com.example.appelsin.domain

import com.example.appelsin.data.GetImageDataRepositoryImpl


class LoadDogImageUseCase(private val repository: GetImageDataRepositoryImpl) {

    suspend fun loadDogImageUrl(): String? {
        return try {
            val data = repository.loadImage()
            data.url
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}
