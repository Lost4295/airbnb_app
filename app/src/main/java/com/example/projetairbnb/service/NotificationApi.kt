package com.example.projetairbnb.service

import retrofit2.http.Body
import retrofit2.http.POST

data class NotificationData(
    val senderId: String,
    val sender: String,
    val receiver: String,
    val text: String
)

interface NotificationApi {

    @POST("send-message")
    suspend fun sendNotification(@Body data: NotificationData)
}