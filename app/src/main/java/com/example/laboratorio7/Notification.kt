package com.example.laboratorio7.model

import java.time.LocalDateTime

// Solo 2 tipos, como en el enunciado/screenshot
enum class NotificationType { INFORMATIVE, TRAINING }

data class AppNotification(
    val id: Int,
    val type: NotificationType,
    val title: String,
    val body: String,
    val dateTime: LocalDateTime
)
