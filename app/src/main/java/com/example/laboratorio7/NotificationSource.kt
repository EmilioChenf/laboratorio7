package com.example.laboratorio7.data

import com.example.laboratorio7.model.AppNotification
import com.example.laboratorio7.model.NotificationType
import java.time.LocalDateTime
import java.time.temporal.ChronoUnit
import kotlin.random.Random

/** Genera EXACTAMENTE 50 notificaciones con solo 2 tipos. */
fun generateFakeNotifications(seed: Int = 7): List<AppNotification> {
    val r = Random(seed)

    val titlesInformative = listOf(
        "Nueva versión disponible",
        "Mantenimiento programado",
        "Cambios en Términos y Condiciones"
    )
    val titlesTraining = listOf(
        "Nueva capacitación",
        "¡Mañana capacitación de ICTA!",
        "Workshop: Buenas prácticas"
    )

    fun bodyFor(t: NotificationType) = when (t) {
        NotificationType.INFORMATIVE ->
            "La aplicación ha sido actualizada. Ve a la Play Store y actualízala."
        NotificationType.TRAINING ->
            "No te olvides de asistir a la capacitación. ¡Te esperamos!"
    }

    val now = LocalDateTime.now()
    return List(50) { i ->
        val type = if (r.nextBoolean()) NotificationType.INFORMATIVE else NotificationType.TRAINING
        val title = when (type) {
            NotificationType.INFORMATIVE -> titlesInformative.random(r)
            NotificationType.TRAINING    -> titlesTraining.random(r)
        }
        val hoursAgo = r.nextInt(1, 40 * 24)
        AppNotification(
            id = i,
            type = type,
            title = title,
            body = bodyFor(type),
            dateTime = now.minus(hoursAgo.toLong(), ChronoUnit.HOURS)
        )
    }.sortedByDescending { it.dateTime }
}
