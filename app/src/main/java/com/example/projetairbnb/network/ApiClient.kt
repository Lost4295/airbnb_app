package com.example.projetairbnb.network

import okhttp3.Authenticator
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object ApiClient {

    // -------------------------------------------------------- //
    // --- HTTP client responsible for managing connections --- //
    // -------------------------------------------------------- //

    fun createOkHttpClient(
        tokenInterceptor: Interceptor? = null,
        authenticator: Authenticator? = null
    ): OkHttpClient {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        val builder = OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)

        tokenInterceptor?.let { builder.addInterceptor(it) }
        builder.addInterceptor(logging)
        authenticator?.let { builder.authenticator(it) }

        return builder.build()
    }

    // -------------------------------------------- //
    // --- Turns Kotlin interface into HTTP API --- //
    // -------------------------------------------- //

    fun createRetrofit(baseUrl: String, okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
}