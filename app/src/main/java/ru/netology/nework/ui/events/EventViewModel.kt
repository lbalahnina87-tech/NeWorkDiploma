package ru.netology.nework.ui.events

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import ru.netology.nework.domain.model.Event
import ru.netology.nework.domain.model.EventType

class EventViewModel : ViewModel() {

    private val _state = MutableStateFlow(
        EventListUiState(
            events = initialEvents,
        ),
    )

    val state: StateFlow<EventListUiState> = _state.asStateFlow()

    fun toggleLike(eventId: Long) {
        _state.update { currentState ->
            currentState.copy(
                events = currentState.events.map { event ->
                    if (event.id == eventId) {
                        val newLikedByMe = !event.likedByMe

                        event.copy(
                            likedByMe = newLikedByMe,
                            likes = if (newLikedByMe) {
                                event.likes + 1
                            } else {
                                (event.likes - 1).coerceAtLeast(0)
                            },
                        )
                    } else {
                        event
                    }
                },
            )
        }
    }

    private companion object {

        val initialEvents = listOf(
            Event(
                id = 1,
                author = "Lydia Westervelt",
                published = "11.05.22 11:21",
                type = EventType.OFFLINE,
                eventDate = "16.05.22 12:00",
                content = "Приглашаю провести уютный вечер за увлекательными играми! " +
                        "У нас есть несколько вариантов настолок, подходящих для любой компании.",
                link = "https://m2.material.io/components/cards",
                likedByMe = true,
                likes = 2,
                participants = 2,
            ),
            Event(
                id = 2,
                author = "Adison Levin",
                published = "21.08.22 14:23",
                type = EventType.ONLINE,
                eventDate = "28.08.22 19:00",
                content = "Приглашаем вас на увлекательную лекцию о том, " +
                        "как правильно дрессировать котиков!",
                likedByMe = false,
                likes = 0,
                participants = 0,
            ),
        )
    }
}