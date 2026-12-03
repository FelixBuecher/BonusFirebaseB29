package de.felixbuecher.bonusfirebaseb29.remote.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.toObjects
import de.felixbuecher.bonusfirebaseb29.domain.model.Chat
import de.felixbuecher.bonusfirebaseb29.domain.repository.ChatRepository
import de.felixbuecher.bonusfirebaseb29.remote.CollectionNames
import de.felixbuecher.bonusfirebaseb29.remote.model.ChatDto
import de.felixbuecher.bonusfirebaseb29.remote.model.toChat
import de.felixbuecher.bonusfirebaseb29.util.FirebaseUtils.requireUserId
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class ChatRepositoryImpl(
    val auth: FirebaseAuth,
    val db: FirebaseFirestore
): ChatRepository {
    override fun getChats(): Flow<List<Chat>> = callbackFlow {
        val userId = requireUserId(auth)
        val listener = db.collection(CollectionNames.CHATS)
                .whereArrayContains("members", userId)
                .addSnapshotListener { snapshot, exception ->
                    if(exception != null) {
                        close(exception)
                        return@addSnapshotListener
                    }
                    val chats = snapshot?.toObjects<ChatDto>()?.map { it.toChat() } ?: emptyList()
                    trySend(chats)
                }
        awaitClose { listener.remove() }
    }

    override suspend fun createChat(
        name: String,
        members: List<String>
    ): Result<Unit> = runCatching {
        val userId = requireUserId(auth)
        db.collection(CollectionNames.CHATS)
                .add(
                    ChatDto(
                        name = name,
                        members = members + userId
                    )
                )
                .await()
    }
}