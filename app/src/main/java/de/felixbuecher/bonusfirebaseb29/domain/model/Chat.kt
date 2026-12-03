package de.felixbuecher.bonusfirebaseb29.domain.model

data class Chat(
    val id: String,
    val name: String,
    val lastMessage: String = "",
    val members: List<String> = emptyList(),
)