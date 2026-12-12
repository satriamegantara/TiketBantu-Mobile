package com.example.tiketbantu.domain.repository

import com.example.tiketbantu.domain.model.User
import kotlinx.coroutines.flow.Flow

/**
 * Domain repository contract for Authentication & Session management.
 */
interface AuthRepository {
    fun getCurrentUser(): Flow<User?> //mengembalikan flow user yang sedang login
    suspend fun login(email: String, passwordHash: String): Result<User> //fungsi untuk login
    suspend fun register(
        name: String,
        email: String,
        nimNip: String?,
        passwordHash: String
    ): Result<User> //fungsi untuk register

    suspend fun logout() //fungsi untuk logout
    suspend fun isLoggedIn(): Boolean //fungsi untuk mengecek apakah user sedang login
}
