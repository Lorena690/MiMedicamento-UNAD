package com.unad.mimedicamento.notifications

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.material3.Divider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.unad.mimedicamento.ui.theme.Typography

@Composable
fun Notifications(modifier: Modifier) {
    val notifications = listOf(
        NotificationData("Tomar Acetaminofén", "2024-05-07 14:30"),
        NotificationData("Tomar Acetaminofén", "2024-05-10 10:00"),
        NotificationData("Tomar Acetaminofén", "2024-05-10 10:00"),
        NotificationData("Tomar Acetaminofén", "2024-05-10 10:00"),
        NotificationData("Tomar Acetaminofén", "2024-05-10 10:00"),
        NotificationData("Tomar Acetaminofén", "2024-05-10 10:00"),
        NotificationData("Tomar Acetaminofén", "2024-05-10 10:00"),
        NotificationData("Tomar Acetaminofén", "2024-05-10 10:00"),
        NotificationData("Tomar Acetaminofén", "2024-05-10 10:00"),
        NotificationData("Tomar Acetaminofén", "2024-05-10 10:00"),
        NotificationData("Tomar Acetaminofén", "2024-05-10 10:00"),
        NotificationData("Tomar Acetaminofén", "2024-05-10 10:00"),
        NotificationData("Tomar Acetaminofén", "2024-05-10 10:00"),
        NotificationData("Tomar Acetaminofén", "2024-05-10 10:00"),
        NotificationData("Tomar Acetaminofén", "2024-05-10 10:00"),
        NotificationData("Tomar Acetaminofén", "2024-05-10 10:00"),
        NotificationData("Tomar Acetaminofén", "2024-05-10 10:00"),
        NotificationData("Tomar Acetaminofén", "2024-05-10 10:00")
    )

    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = "Próximas Dosis", style = Typography.displayMedium)
    }

    Spacer(modifier = Modifier.height(8.dp))
    LazyColumn(
        modifier = modifier.padding(16.dp)
    ) {
        items(notifications.size) { index ->
            val notification = notifications[index]
            NotificationItem(notification) // Custom composable for each notification
        }
    }
}

@Composable
fun NotificationItem(notification: NotificationData) {

    ListItem(
        headlineContent = { Text(text = notification.title, style = Typography.bodyMedium) },
        supportingContent = { Text(text = notification.timestamp, style = Typography.bodySmall) },
        leadingContent = {
            Icon(Icons.Filled.Notifications, contentDescription = "Notificación")
        }
    )
    Divider()
}
