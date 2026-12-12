package ru.netology.nework.domain.model

enum class EventType {
    ONLINE,
    OFFLINE,
}

data class Event(
    val id: Long,
    val author: String,
    val published: String,
    val type: EventType,
    val eventDate: String,
    val content: String,
    val link: String? = null,
    val attachment: Attachment? = null,
    val likedByMe: Boolean = false,
    val likes: Int = 0,
    val participants: Int = 0,
    val participatedByMe: Boolean = false,
    val ownedByMe: Boolean = false,
)