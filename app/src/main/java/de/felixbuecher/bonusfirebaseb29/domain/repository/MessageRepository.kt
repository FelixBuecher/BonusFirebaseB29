package de.felixbuecher.bonusfirebaseb29.domain.repository

import de.felixbuecher.bonusfirebaseb29.domain.model.Message
import kotlinx.coroutines.flow.Flow

interface MessageRepository {
    fun getMessagesForChat(chatId: String): Flow<List<Message>>

    suspend fun sendMessage(content: String, chatId: String): Result<Unit>
}