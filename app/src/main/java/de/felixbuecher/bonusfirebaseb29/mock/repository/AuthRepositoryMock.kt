package de.felixbuecher.bonusfirebaseb29.mock.repository

import de.felixbuecher.bonusfirebaseb29.domain.model.AppUser
import de.felixbuecher.bonusfirebaseb29.domain.repository.AuthRepository
import de.felixbuecher.bonusfirebaseb29.mock.model.AuthUserMock
import kotlinx.coroutines.cancel
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.map
import java.util.UUID

object MockAuthStateHolder {
    private val _currentUser = MutableStateFlow<AuthUserMock?>(null)
    var currentUser: AuthUserMock?
        get() = _currentUser.value
        set(value) { _currentUser.value = value }

    val currentUserFlow: StateFlow<AuthUserMock?> = _currentUser.asStateFlow()
}

class AuthRepositoryMock: AuthRepository {

    private val fakeAuthUsers = mutableListOf<AuthUserMock>()

    override val authState: Flow<Boolean> = MockAuthStateHolder.currentUserFlow
            .map { it != null }

    override suspend fun loginWithEmailPassword(
        email: String,
        password: String
    ): Result<Unit> = runCatching {
        val authUser = fakeAuthUsers.firstOrNull {
            it.email == email && it.passsword == password
        }
        if (authUser == null) return@runCatching

        MockAuthStateHolder.currentUser = authUser
    }

    override suspend fun registerWithEmailPassword(
        email: String,
        password: String,
        username: String
    ): Result<Unit> = runCatching {
        val authUserExists = fakeAuthUsers.any {
            it.email == email
        }
        if (authUserExists) return@runCatching

        val id = UUID.randomUUID().toString()
        val authUser = AuthUserMock(
            id,
            email,
            password
        )
        fakeAuthUsers.add(authUser)

        MockAppUserDatabase.addUser(
            AppUser(
                id,
                username
            )
        )

        MockAuthStateHolder.currentUser = authUser
    }

    override suspend fun loginAnon(): Result<Unit> = runCatching {
        // We dont do that here
    }

    override suspend fun logout(): Result<Unit> = runCatching {
        MockAuthStateHolder.currentUser = null
    }
}