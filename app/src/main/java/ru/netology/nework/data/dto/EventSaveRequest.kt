package ru.netology.nework.data.dto

import ru.netology.nework.domain.model.EventType

data class EventSaveRequest(
    val id: Long = 0,
    val content: String,
    val datetime: String,
    val type: EventType,
    val link: String? = null,
    val speakerIds: List<Long> = emptyList(),
)