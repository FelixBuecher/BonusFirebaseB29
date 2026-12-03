package de.felixbuecher.bonusfirebaseb29.domain.repository

import de.felixbuecher.bonusfirebaseb29.domain.model.Chat
import kotlinx.coroutines.flow.Flow

interface ChatRepository {
    fun getChats(): Flow<List<Chat>>

    suspend fun createChat(name: String, members: List<String>): Result<Unit>
}