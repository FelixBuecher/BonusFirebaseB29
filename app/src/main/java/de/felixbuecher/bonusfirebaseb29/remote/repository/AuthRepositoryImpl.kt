package de.felixbuecher.bonusfirebaseb29.remote.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import de.felixbuecher.bonusfirebaseb29.domain.repository.AuthRepository
import de.felixbuecher.bonusfirebaseb29.remote.CollectionNames
import de.felixbuecher.bonusfirebaseb29.remote.model.AppUserDto
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class AuthRepositoryImpl(
    val auth: FirebaseAuth,
    val db: FirebaseFirestore
): AuthRepository {
    override val authState: Flow<Boolean> = callbackFlow {
        val listener = FirebaseAuth.AuthStateListener { firebaseAuth ->
            trySend(firebaseAuth.currentUser != null)
        }
        auth.addAuthStateListener(listener)
        awaitClose {
            auth.removeAuthStateListener(listener)
        }
    }

    override suspend fun loginWithEmailPassword(
        email: String,
        password: String
    ): Result<Unit> = runCatching {
        auth.signInWithEmailAndPassword(email, password).await()
    }

    override suspend fun registerWithEmailPassword(
        email: String,
        password: String,
        username: String
    ): Result<Unit> = runCatching {
        val authUser = auth.createUserWithEmailAndPassword(email, password).await()
        db.collection(CollectionNames.USERS)
                .document(authUser.user?.uid!!)
                .set(
                    AppUserDto(userName = username)
                )
                .await()
        // .add() == .document().set() != .document("HIER EINE ID").set()
    }

    override suspend fun loginAnon(): Result<Unit> = runCatching {
        auth.signInAnonymously().await()
    }

    override suspend fun logout(): Result<Unit> = runCatching {
        auth.signOut()
    }
}