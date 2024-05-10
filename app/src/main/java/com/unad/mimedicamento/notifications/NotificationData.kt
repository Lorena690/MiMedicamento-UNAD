package com.unad.mimedicamento.notifications

data class NotificationData(
    val title: String,
    val timestamp: String,
    val content: String? = null,
    val priority: NotificationPriority = NotificationPriority.DEFAULT
)

enum class NotificationPriority {
    LOW,
    DEFAULT,
    HIGH
}