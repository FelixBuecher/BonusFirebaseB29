package de.felixbuecher.bonusfirebaseb29.domain.repository

import de.felixbuecher.bonusfirebaseb29.domain.model.AppUser
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun getCurrentUser(): Flow<AppUser>

    suspend fun getUserById(userId: String): Result<AppUser>
}