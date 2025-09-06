package com.example.laboratorio7.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.laboratorio7.model.AppNotification
import com.example.laboratorio7.model.NotificationType
import com.example.laboratorio7.util.pretty

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationsScreen(
    allNotifications: List<AppNotification>,
    modifier: Modifier = Modifier
) {
    var selected by remember { mutableStateOf<NotificationType?>(null) }

    val filtered = remember(allNotifications, selected) {
        if (selected == null) allNotifications else allNotifications.filter { it.type == selected }
    }

    Scaffold(topBar = { TopAppBar(title = { Text("Notificaciones") }) }) { padding ->
        Column(
            modifier
                .padding(padding)
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .fillMaxSize()
        ) {
            Text(
                text = "Tipos de notificaciones",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            FilterRow(
                selected = selected,
                onSelect = { clicked -> selected = if (selected == clicked) null else clicked }
            )

            Spacer(Modifier.height(12.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 24.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(filtered, key = { it.id }) { n -> NotificationCard(n) }
            }
        }
    }
}

@Composable
private fun FilterRow(
    selected: NotificationType?,
    onSelect: (NotificationType) -> Unit
) {
    // EXACTAMENTE dos chips
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        FilterChip(
            selected = selected == NotificationType.INFORMATIVE,
            onClick = { onSelect(NotificationType.INFORMATIVE) },
            label = { Text("Informativas") },
            leadingIcon = { if (selected == NotificationType.INFORMATIVE) Icon(Icons.Default.Check, null) }
        )
        FilterChip(
            selected = selected == NotificationType.TRAINING,
            onClick = { onSelect(NotificationType.TRAINING) },
            label = { Text("Capacitaciones") },
            leadingIcon = { if (selected == NotificationType.TRAINING) Icon(Icons.Default.Check, null) }
        )
    }
}

@Composable
private fun NotificationCard(n: AppNotification) {
    val (container, onContainer) = colorsFor(n.type)

    OutlinedCard(shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Ícono circular con contraste correcto (onContainer sobre container)
            Box(
                modifier = Modifier.size(44.dp).clip(CircleShape).background(container),
                contentAlignment = Alignment.Center
            ) {
                val icon = when (n.type) {
                    NotificationType.INFORMATIVE -> Icons.Default.Notifications
                    NotificationType.TRAINING    -> Icons.Default.Event
                }
                Icon(icon, contentDescription = null, tint = onContainer)
            }

            Spacer(Modifier.width(16.dp))

            Column(Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = n.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = n.dateTime.pretty(),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(Modifier.height(6.dp))
                Text(
                    text = n.body,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

/** Colores de fondo y de ícono "opuesto" para cada tipo (Material 3). */
@Composable
private fun colorsFor(type: NotificationType): Pair<Color, Color> {
    val c = MaterialTheme.colorScheme
    return when (type) {
        NotificationType.INFORMATIVE -> c.secondaryContainer to c.onSecondaryContainer
        NotificationType.TRAINING    -> c.tertiaryContainer to c.onTertiaryContainer
    }
}
