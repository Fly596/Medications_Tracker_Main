package com.galeria.medicationstracker.domain.auth.repository

interface AuthRepository {

    suspend fun signIn(email: String, password: String): Result<Unit>

    suspend fun signUp(email: String, password: String): Result<Unit>

    suspend fun resetPassword(email: String): Result<Unit>

    suspend fun getUserId(): Result<String?>

    suspend fun getUserEmail(): Result<String?>
}