package de.felixbuecher.bonusfirebaseb29.remote.model

import com.google.firebase.firestore.DocumentId
import de.felixbuecher.bonusfirebaseb29.domain.model.AppUser

data class AppUserDto(
    @DocumentId
    val id: String = "",
    val userName: String = ""
)

fun AppUserDto.toAppUser(): AppUser = AppUser(
    id = this.id,
    username = this.userName
)