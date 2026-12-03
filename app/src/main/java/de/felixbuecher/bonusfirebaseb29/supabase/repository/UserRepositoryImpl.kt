package de.felixbuecher.bonusfirebaseb29.supabase.repository

import de.felixbuecher.bonusfirebaseb29.domain.model.AppUser
import de.felixbuecher.bonusfirebaseb29.domain.repository.UserRepository
import de.felixbuecher.bonusfirebaseb29.mock.repository.MockAppUserDatabase
import de.felixbuecher.bonusfirebaseb29.supabase.TableNames
import de.felixbuecher.bonusfirebaseb29.supabase.model.AppUserDtoSupa
import de.felixbuecher.bonusfirebaseb29.supabase.model.toAppUser
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.annotations.SupabaseExperimental
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.realtime.selectAsFlow
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.mapNotNull

class UserRepositoryImplSupa(
    private val client: SupabaseClient
): UserRepository {
    @OptIn(SupabaseExperimental::class)
    override fun getCurrentUser(): Flow<AppUser> = flow {
        val userId = client.auth.currentUserOrNull()?.id ?: error("Nicht Eingeloggt")
        emitAll(
            client.from(TableNames.USERS)
                    .selectAsFlow(
                        AppUserDtoSupa::id,
                        filter = { eq("id", userId) }
                    )
                    .mapNotNull { rows -> rows.firstOrNull()?.toAppUser() }
        )
    }

    override suspend fun getUserById(userId: String): Result<AppUser> = runCatching {
        MockAppUserDatabase.appUsersFlow.value.first()
    }

}