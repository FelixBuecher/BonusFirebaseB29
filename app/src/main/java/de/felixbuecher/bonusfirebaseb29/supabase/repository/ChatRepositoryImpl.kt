package de.felixbuecher.bonusfirebaseb29.supabase.repository

import de.felixbuecher.bonusfirebaseb29.domain.model.Chat
import de.felixbuecher.bonusfirebaseb29.domain.repository.ChatRepository
import de.felixbuecher.bonusfirebaseb29.supabase.TableNames
import de.felixbuecher.bonusfirebaseb29.supabase.model.ChatDtoSupa
import de.felixbuecher.bonusfirebaseb29.supabase.model.toChat
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.annotations.SupabaseExperimental
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.realtime.selectAsFlow
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ChatRepositoryImplSupa(
    private val client: SupabaseClient
): ChatRepository {
    @OptIn(SupabaseExperimental::class)
    override fun getChats(): Flow<List<Chat>> = client.from(TableNames.CHATS)
            .selectAsFlow(ChatDtoSupa::id)
            .map { chats ->
                chats.map { it.toChat() }
            }

    override suspend fun createChat(
        name: String,
        members: List<String>
    ): Result<Unit> = runCatching {
        val userId = client.auth.currentUserOrNull()?.id ?: error("Nicht Eingeloggt")
        client.from(TableNames.CHATS)
                .insert(
                    ChatDtoSupa(
                        name = name,
                        members = (members + userId)
                    )
                )
    }
}