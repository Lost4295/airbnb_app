package com.example.projetairbnb.service

import com.example.projetairbnb.ui.viewModels.PaymentIntentResponse
import retrofit2.http.Body
import retrofit2.http.POST

data class PaymentIntentRequest(
    val amount: Int,       // montant en centimes
    val currency: String   // ex: "eur"
)

interface PaymentApi {
    @POST("create_payment_intent")
    suspend fun createPaymentIntent(
        @Body request: PaymentIntentRequest
    ): PaymentIntentResponse
}