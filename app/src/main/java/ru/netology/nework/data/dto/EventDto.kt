package ru.netology.nework.data.dto

import ru.netology.nework.domain.model.EventType

data class EventDto(
    val id: Long,
    val authorId: Long,
    val author: String,
    val authorAvatar: String? = null,
    val authorJob: String? = null,
    val content: String,
    val datetime: String,
    val published: String,
    val coords: CoordinatesDto? = null,
    val type: EventType,
    val likeOwnerIds: List<Long> = emptyList(),
    val likedByMe: Boolean = false,
    val speakerIds: List<Long> = emptyList(),
    val participantsIds: List<Long> = emptyList(),
    val participatedByMe: Boolean = false,
    val attachment: AttachmentDto? = null,
    val link: String? = null,
    val ownedByMe: Boolean = false,
    val users: Map<Long, UserPreviewDto> = emptyMap(),
)
