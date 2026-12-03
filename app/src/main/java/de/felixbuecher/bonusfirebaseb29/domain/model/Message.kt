package de.felixbuecher.bonusfirebaseb29.domain.model

import kotlin.time.ExperimentalTime
import kotlin.time.Instant


data class Message @OptIn(ExperimentalTime::class) constructor(
    val id: String,
    val sender: String,
    val timestamp: Instant,
    val content: String
)