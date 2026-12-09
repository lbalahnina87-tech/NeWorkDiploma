package ru.netology.nework.ui.events

import ru.netology.nework.domain.model.Event

data class EventListUiState(
    val events: List<Event> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessageRes: Int? = null,
    val actionErrorMessageRes: Int? = null,
)
