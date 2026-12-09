package ru.netology.nework.ui.events

import ru.netology.nework.domain.model.Event

data class EventDetailsUiState(
    val event: Event? = null,
    val isLoading: Boolean = false,
    val errorMessageRes: Int? = null,
    val actionErrorMessageRes: Int? = null,
)