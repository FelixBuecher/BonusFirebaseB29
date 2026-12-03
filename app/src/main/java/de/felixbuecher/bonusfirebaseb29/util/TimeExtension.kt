package de.felixbuecher.bonusfirebaseb29.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun Date.toChatTime(): String = SimpleDateFormat(
    "HH:mm",
    Locale.getDefault()
).format(this)