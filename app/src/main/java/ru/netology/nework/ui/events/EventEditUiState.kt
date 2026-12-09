package ru.netology.nework.ui.events

import ru.netology.nework.domain.model.EventType

data class EventEditUiState(
    val eventId: Long = 0,
    val content: String = "",
    val type: EventType = EventType.ONLINE,
    val date: String = "",
    val time: String = "",
    val link: String = "",
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val showContentError: Boolean = false,
    val showDateError: Boolean = false,
    val showTimeError: Boolean = false,
    val errorMessageRes: Int? = null,
) {
    val isEditing: Boolean
        get() = eventId != 0L
}