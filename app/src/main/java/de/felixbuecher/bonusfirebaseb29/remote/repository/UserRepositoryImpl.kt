package de.felixbuecher.bonusfirebaseb29.remote.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.toObject
import de.felixbuecher.bonusfirebaseb29.domain.model.AppUser
import de.felixbuecher.bonusfirebaseb29.domain.repository.UserRepository
import de.felixbuecher.bonusfirebaseb29.remote.CollectionNames
import de.felixbuecher.bonusfirebaseb29.remote.model.AppUserDto
import de.felixbuecher.bonusfirebaseb29.remote.model.toAppUser
import de.felixbuecher.bonusfirebaseb29.util.FirebaseUtils.requireUserId
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class UserRepositoryImpl(
    val auth: FirebaseAuth,
    val db: FirebaseFirestore
): UserRepository {
    override fun getCurrentUser(): Flow<AppUser> = callbackFlow {
        val currentUserId = requireUserId(auth)
        val listener = db.collection(CollectionNames.USERS)
                .document(currentUserId)
                .addSnapshotListener { snapshot, exception ->
                    if(exception != null) {
                        close(exception)
                        return@addSnapshotListener
                    }
                    val user = snapshot?.toObject<AppUserDto>()
                    if (user != null) trySend(user.toAppUser())
                    else throw Exception("User not Found")
                }
        awaitClose { listener.remove() }
    }

    override suspend fun getUserById(userId: String): Result<AppUser> = runCatching {
        val userRef = db.collection(CollectionNames.USERS)
                .document(userId)
                .get()
                .await()
        userRef.toObject<AppUserDto>()?.toAppUser() ?: throw Exception("User not Found")
    }

}