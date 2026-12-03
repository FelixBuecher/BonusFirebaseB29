package de.felixbuecher.bonusfirebaseb29.mock.repository

import de.felixbuecher.bonusfirebaseb29.domain.model.Message
import de.felixbuecher.bonusfirebaseb29.domain.repository.MessageRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.mapNotNull
import kotlinx.coroutines.flow.update
import java.util.UUID
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

object MockMessageDatabase {
    private val _messages = MutableStateFlow<Map<String, List<Message>>>(emptyMap())
    val messagesFlow: StateFlow<Map<String, List<Message>>> = _messages.asStateFlow()

    fun addMessageToChat(chatId: String, message: Message) {
        val map = _messages.value.toMutableMap()
        map[chatId] = (_messages.value[chatId] ?: emptyList()) + message
        _messages.update { map }
    }
}

class MessageRepositoryMock: MessageRepository {
    override fun getMessagesForChat(chatId: String): Flow<List<Message>> = MockMessageDatabase.messagesFlow.mapNotNull { messageMap -> messageMap[chatId] }

    @OptIn(ExperimentalTime::class)
    override suspend fun sendMessage(
        content: String,
        chatId: String
    ): Result<Unit> = runCatching {
        val currentAuthUser = MockAuthStateHolder.currentUser ?: return@runCatching
        val currentAppUser = MockAppUserDatabase.appUsersFlow.value
                .first { it.id == currentAuthUser.id}

        val message = Message(
            UUID.randomUUID().toString(),
            currentAppUser.id,
            Clock.System.now(),
            content
        )

        MockChatDatabase.updateChat(
            MockChatDatabase.chatsFlow.value
            .first { it.id == chatId }
                    .copy(lastMessage = content)
        )

        MockMessageDatabase.addMessageToChat(
            chatId,
            message
        )
    }
}