package de.felixbuecher.bonusfirebaseb29.domain.repository

import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    val authState: Flow<Boolean>
    suspend fun loginWithEmailPassword(email: String, password: String): Result<Unit>
    suspend fun registerWithEmailPassword(email: String, password: String, username: String): Result<Unit>
    suspend fun loginAnon(): Result<Unit>
    suspend fun logout(): Result<Unit>
}