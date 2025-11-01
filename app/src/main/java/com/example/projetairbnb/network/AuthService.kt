package com.example.projetairbnb.network

import com.example.projetairbnb.network.dto.MessageResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface AuthService {

    // --- Création d'utilisateur ---
    @POST("auth/signup")
    suspend fun signup(
        @Body request: SignupRequest
    ): Response<SignupResponse>

    // --- Connexion de l'utilisateur ---
    @POST("auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>

    // --- Refresh token ---
    @POST("auth/refresh")
    suspend fun refresh(
        @Body request: RefreshRequest
    ): Response<RefreshResponse>

    // --- Récupère les informations de l'utilisateur connecté ---
    @GET("auth/me")
    suspend fun me(): Response<UserResponse>

    // --- Déconnecte l'utilisateur ---
    @POST("auth/logout")
    suspend fun logout(): Response<MessageResponse>

    // --- Modification du mot de passe de l'utilisateur ---
    @POST("auth/reset-password")
    suspend fun resetPassword(
        @Body request: ResetPasswordRequest
    ): Response<MessageResponse>

}


// --- Signup ---
data class SignupRequest(
    val email: String,
    val password: String,
    val displayName: String
)

data class SignupResponse(
    val message: String?,
    val userId: Long? = null
)


// --- Login ---
data class LoginRequest(
    val email: String,
    val password: String,
    val rememberMe: Boolean
)

data class LoginResponse(
    val accessToken: String,
    val refreshToken: String,
    val expiresIn: Long,
    val user: UserResponse? = null
)


// --- Refresh ---
data class RefreshRequest(
    val refreshToken: String
)

data class RefreshResponse(
    val accessToken: String,
    val refreshToken: String,
    val expiresIn: Long
)


// --- User ---
data class UserResponse(
    val id: Long,
    val email: String,
    val displayName: String
)


// --- Reset password ---
data class ResetPasswordRequest(
    val email: String
)