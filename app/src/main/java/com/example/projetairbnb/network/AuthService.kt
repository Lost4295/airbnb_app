package com.example.projetairbnb.network

interface AuthService {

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