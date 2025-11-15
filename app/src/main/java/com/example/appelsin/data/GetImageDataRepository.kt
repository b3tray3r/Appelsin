package com.example.appelsin.data

import retrofit2.http.GET

interface GetImageDataRepository {

    @GET("woof.json")
    suspend fun loadImage(): ImageData

}