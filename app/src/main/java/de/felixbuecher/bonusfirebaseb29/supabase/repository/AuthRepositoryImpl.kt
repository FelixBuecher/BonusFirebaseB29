package de.felixbuecher.bonusfirebaseb29.supabase.repository

import de.felixbuecher.bonusfirebaseb29.domain.repository.AuthRepository
import de.felixbuecher.bonusfirebaseb29.supabase.TableNames
import de.felixbuecher.bonusfirebaseb29.supabase.model.AppUserDtoSupa
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import io.github.jan.supabase.auth.status.SessionStatus
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class AuthRepositoryImplSupa(
    private val client: SupabaseClient
): AuthRepository {
    override val authState: Flow<Boolean> = client.auth.sessionStatus.map { it is SessionStatus.Authenticated }

    override suspend fun loginWithEmailPassword(
        email: String,
        password: String
    ): Result<Unit> = runCatching {
        client.auth.signInWith(Email) {
            this.email = email
            this.password = password
        }
    }

    override suspend fun registerWithEmailPassword(
        email: String,
        password: String,
        username: String
    ): Result<Unit> = runCatching {
        client.auth.signUpWith(Email) {
            this.email = email
            this.password = password
        }
        val userId = client.auth.currentUserOrNull()?.id ?: error("Fehler beim Erstellen des Nutzers")
        client.postgrest.from(TableNames.USERS)
                .insert(AppUserDtoSupa(userId, username))
    }

    override suspend fun loginAnon(): Result<Unit> = runCatching {
        client.auth.signInAnonymously()
    }

    override suspend fun logout(): Result<Unit> = runCatching {
        client.auth.signOut()
    }
}