package de.felixbuecher.bonusfirebaseb29.util

import com.google.firebase.auth.FirebaseAuth

object FirebaseUtils {
    fun requireUserId(auth: FirebaseAuth): String = auth.currentUser?.uid ?: throw Exception("Not Logged In")
}