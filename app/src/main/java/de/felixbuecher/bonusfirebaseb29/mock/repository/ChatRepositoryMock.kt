package de.felixbuecher.bonusfirebaseb29.mock.repository

import de.felixbuecher.bonusfirebaseb29.domain.model.Chat
import de.felixbuecher.bonusfirebaseb29.domain.repository.ChatRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID

object MockChatDatabase {
    private val _chats = MutableStateFlow<List<Chat>>(emptyList())
    val chatsFlow: StateFlow<List<Chat>> = _chats.asStateFlow()

    fun addChat(chat: Chat) {
        _chats.update { it + chat }
    }

    fun updateChat(updated: Chat) {
        _chats.value = _chats.value.map { if (it.id == updated.id) updated else it }
    }
}

class ChatRepositoryMock: ChatRepository {
    override fun getChats(): Flow<List<Chat>> = MockChatDatabase.chatsFlow

    override suspend fun createChat(
        name: String,
        members: List<String>
    ): Result<Unit> = runCatching {
        val newChat = Chat(
            UUID.randomUUID().toString(),
            name,
            "",
            members
        )
        MockChatDatabase.addChat(newChat)
    }

}