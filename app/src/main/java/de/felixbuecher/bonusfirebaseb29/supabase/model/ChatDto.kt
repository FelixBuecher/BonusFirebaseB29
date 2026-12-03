package de.felixbuecher.bonusfirebaseb29.supabase.model

import de.felixbuecher.bonusfirebaseb29.domain.model.Chat
import de.felixbuecher.bonusfirebaseb29.domain.model.Message
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.time.Clock
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@Serializable
data class ChatDtoSupa(
    val id: String? = null,
    val name: String = "",
    @SerialName("last_message")
    val lastMessage: String = "",
    val members: List<String> = emptyList()
)

@Serializable
data class MessageDtoSupa @OptIn(ExperimentalTime::class) constructor(
    val id: String? = null,
    val sender: String = "",
    val timestamp: Instant? = null,
    val content: String = "",
    @SerialName("chat_id")
    val chatId: String = ""
)

fun ChatDtoSupa.toChat(): Chat {
    return Chat(
        id = this.id ?: "",
        name = this.name,
        lastMessage = this.lastMessage,
        members = members
    )
}

@OptIn(ExperimentalTime::class)
fun MessageDtoSupa.toMessage(): Message = Message(
    id ?: "",
    sender,
    timestamp ?: Clock.System.now(),
    content
)