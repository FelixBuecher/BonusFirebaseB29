package de.felixbuecher.bonusfirebaseb29.supabase.repository

import de.felixbuecher.bonusfirebaseb29.domain.model.Message
import de.felixbuecher.bonusfirebaseb29.domain.repository.MessageRepository
import de.felixbuecher.bonusfirebaseb29.supabase.TableNames
import de.felixbuecher.bonusfirebaseb29.supabase.model.MessageDtoSupa
import de.felixbuecher.bonusfirebaseb29.supabase.model.toMessage
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.annotations.SupabaseExperimental
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.realtime.selectAsFlow
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlin.time.ExperimentalTime

class MessageRepositoryImplSupa(
    private val client: SupabaseClient
): MessageRepository {
    @OptIn(SupabaseExperimental::class)
    override fun getMessagesForChat(chatId: String): Flow<List<Message>> = client.from(TableNames.MESSAGES)
            .selectAsFlow(
                MessageDtoSupa::id,
                filter = {
                    eq("chat_id", chatId)
                }
            )
            .map { messages ->
                messages.sortedBy { it.timestamp }.map { it.toMessage() }
            }

    @OptIn(ExperimentalTime::class)
    override suspend fun sendMessage(
        content: String,
        chatId: String
    ): Result<Unit> = runCatching {
        val userId = client.auth.currentUserOrNull()?.id ?: error("Nicht Eingeloggt")
        client.from(TableNames.MESSAGES).insert(
            MessageDtoSupa(
                sender = userId,
                content = content,
                chatId = chatId
            )
        )

        client.from(TableNames.CHATS).update({
            set(
                "last_message",
                content
            )
        }) {
            filter { eq("id", chatId) }
        }
    }

}