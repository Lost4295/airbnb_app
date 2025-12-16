package com.example.projetairbnb.service

import com.example.projetairbnb.bdd.entity.ApartmentEntity
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

data class ApartmentResponse(
    val data: List<ApartmentEntity>
)

interface ApartmentService {

    @GET("appartements")
    suspend fun getApartments(): ApartmentResponse

    @GET("appartements/{id}")
    suspend fun getApartmentById(@Path("id") id: Long): ApartmentEntity

    @POST("appartements")
    suspend fun addApartment(@Body apartment: ApartmentEntity): ApartmentEntity

    @PUT("appartements/{id}")
    suspend fun updateApartment(@Body apartment: ApartmentEntity): ApartmentEntity

    @DELETE("appartements/{id}")
    suspend fun deleteApartment(@Path("id") id: Long)
}