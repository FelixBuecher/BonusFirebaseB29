package de.felixbuecher.bonusfirebaseb29.remote.model

import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import de.felixbuecher.bonusfirebaseb29.domain.model.Chat
import de.felixbuecher.bonusfirebaseb29.domain.model.Message
import kotlin.time.ExperimentalTime
import kotlin.time.toKotlinInstant

data class ChatDto(
    @DocumentId
    val id: String = "",
    val name: String = "",
    val lastMessage: String = "",
    val members: List<String> = emptyList()
)

data class MessageDto(
    @DocumentId
    val id: String = "",
    val sender: String = "",
    val timestamp: Timestamp = Timestamp.now(),
    val content: String = ""
)

fun ChatDto.toChat(): Chat {
    return Chat(
        id = this.id,
        name = this.name,
        lastMessage = this.lastMessage,
        members = members
    )
}

@OptIn(ExperimentalTime::class)
fun MessageDto.toMessage(): Message = Message(
    id,
    sender,
    timestamp.toInstant().toKotlinInstant(),
    content
)