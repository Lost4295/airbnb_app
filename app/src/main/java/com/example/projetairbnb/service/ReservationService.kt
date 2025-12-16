package com.example.projetairbnb.service

import com.example.projetairbnb.bdd.entity.LocationEntity
import retrofit2.http.*

data class ReservationResponse(
    val data: List<LocationEntity>
)

interface ReservationService {

    @GET("locations")
    suspend fun getReservations(): ReservationResponse

    @GET("locations/{id}")
    suspend fun getReservationById(@Path("id") id: Int): LocationEntity

    @GET("locations/apartment/{apartmentId}")
    suspend fun getReservationsByApartment(@Path("apartmentId") apartmentId: Long): ReservationResponse

    @GET("locations/user/{userId}")
    suspend fun getReservationsByUser(@Path("userId") userId: String): ReservationResponse

    @POST("locations")
    suspend fun createReservation(@Body reservation: LocationEntity): LocationEntity

    @PUT("locations/{id}")
    suspend fun updateReservation(@Path("id") id: Int, @Body reservation: LocationEntity): LocationEntity

    @DELETE("locations/{id}")
    suspend fun deleteReservation(@Path("id") id: Int)
}
