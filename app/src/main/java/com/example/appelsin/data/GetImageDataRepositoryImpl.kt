package com.example.appelsin.data


class GetImageDataRepositoryImpl: GetImageDataRepository {

    private val api = Retrofit.retrofit.create(GetImageDataRepository::class.java)

    override suspend fun loadImage(): ImageData {
        return api.loadImage()
    }
}
