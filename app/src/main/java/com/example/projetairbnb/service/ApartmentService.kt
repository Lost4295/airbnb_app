package com.example.projetairbnb.service

import androidx.room.TypeConverters
import com.example.projetairbnb.bdd.Converters
import com.example.projetairbnb.bdd.entity.ApartmentEntity
import retrofit2.http.*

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