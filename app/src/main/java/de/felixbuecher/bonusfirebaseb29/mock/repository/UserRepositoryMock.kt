package de.felixbuecher.bonusfirebaseb29.mock.repository

import de.felixbuecher.bonusfirebaseb29.domain.model.AppUser
import de.felixbuecher.bonusfirebaseb29.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.update

object MockAppUserDatabase {
    private val _appUsers = MutableStateFlow<List<AppUser>>(emptyList())
    val appUsersFlow: StateFlow<List<AppUser>> = _appUsers.asStateFlow()

    fun addUser(user: AppUser) {
        _appUsers.update { it + user }
    }
}

class UserRepositoryMock: UserRepository {
    override fun getCurrentUser(): Flow<AppUser> = combine(
        MockAppUserDatabase.appUsersFlow,
        MockAuthStateHolder.currentUserFlow
    ) { users, authUser ->
        users.firstOrNull { it.id == authUser?.id }
    }.filterNotNull()

    override suspend fun getUserById(userId: String): Result<AppUser> = runCatching {
        MockAppUserDatabase.appUsersFlow.value.first {
            it.id == userId
        }
    }
}