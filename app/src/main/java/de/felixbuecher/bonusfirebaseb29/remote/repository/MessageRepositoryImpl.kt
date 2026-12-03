package de.felixbuecher.bonusfirebaseb29.remote.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.toObjects
import de.felixbuecher.bonusfirebaseb29.domain.model.Message
import de.felixbuecher.bonusfirebaseb29.domain.repository.MessageRepository
import de.felixbuecher.bonusfirebaseb29.remote.CollectionNames
import de.felixbuecher.bonusfirebaseb29.remote.model.MessageDto
import de.felixbuecher.bonusfirebaseb29.remote.model.toMessage
import de.felixbuecher.bonusfirebaseb29.util.FirebaseUtils
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class MessageRepositoryImpl(
    private val auth: FirebaseAuth,
    private val db: FirebaseFirestore
): MessageRepository {
    override fun getMessagesForChat(chatId: String): Flow<List<Message>> = callbackFlow {
        val listener = db.collection(CollectionNames.CHATS)
                .document(chatId)
                .collection(CollectionNames.MESSAGES)
                .orderBy("timestamp")
                .addSnapshotListener { snapshot, exception ->
                    if(exception != null) {
                        close(exception)
                        return@addSnapshotListener
                    }
                    val messages = snapshot?.toObjects<MessageDto>()?.map { it.toMessage() } ?: emptyList()
                    trySend(messages)
                }
        awaitClose { listener.remove() }
    }

    override suspend fun sendMessage(
        content: String,
        chatId: String
    ): Result<Unit> = runCatching {
        val userId = FirebaseUtils.requireUserId(auth)
        val message = MessageDto(
            sender = userId,
            content = content
        )
        val chatRef = db.collection(CollectionNames.CHATS)
                .document(chatId)

        chatRef.collection(CollectionNames.MESSAGES)
                .add(message)
                .await()

        chatRef.update("lastMessage", content)
                .await()
    }

}