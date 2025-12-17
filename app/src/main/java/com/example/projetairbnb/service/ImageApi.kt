package com.example.projetairbnb.service

import retrofit2.http.GET
import retrofit2.http.Query

data class ImageExists(
    val exists: Boolean
)

interface ImageApi {

    @GET("check/image/exists")
    suspend fun ifImageExists(@Query("image") image: String ): ImageExists


}