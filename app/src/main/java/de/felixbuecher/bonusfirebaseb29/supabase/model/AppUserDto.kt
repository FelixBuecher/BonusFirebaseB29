package de.felixbuecher.bonusfirebaseb29.supabase.model

import de.felixbuecher.bonusfirebaseb29.domain.model.AppUser
import kotlinx.serialization.Serializable

@Serializable
data class AppUserDtoSupa(
    val id: String? = null,
    val username: String = ""
)

fun AppUserDtoSupa.toAppUser(): AppUser = AppUser(
    id = this.id ?: "",
    username = this.username
)