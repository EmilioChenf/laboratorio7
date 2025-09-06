package com.example.laboratorio7.util

import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

private val es = Locale("es", "ES")
private val fmt = DateTimeFormatter.ofPattern("d MMM · h:mm a", es)

fun LocalDateTime.pretty(): String =
    this.format(fmt).replace("AM", "a. m.").replace("PM", "p. m.")
