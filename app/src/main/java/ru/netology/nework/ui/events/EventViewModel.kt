package ru.netology.nework.ui.events

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import java.io.IOException
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException
import ru.netology.nework.R
import ru.netology.nework.data.repository.EventRepository
import ru.netology.nework.domain.model.Event

@HiltViewModel
class EventViewModel @Inject constructor(
    private val eventRepository: EventRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(EventListUiState())
    val state: StateFlow<EventListUiState> = _state.asStateFlow()

    private val pendingLikeEventIds = mutableSetOf<Long>()
    private val pendingParticipationEventIds = mutableSetOf<Long>()

    fun loadEvents() {
        if (_state.value.isLoading) {
            return
        }

        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = true,
                    errorMessageRes = null,
                )
            }

            try {
                val events = eventRepository.getEvents()

                _state.update {
                    it.copy(events = events)
                }
            } catch (_: IOException) {
                _state.update {
                    it.copy(errorMessageRes = R.string.network_error)
                }
            } catch (_: HttpException) {
                _state.update {
                    it.copy(errorMessageRes = R.string.events_load_error)
                }
            } finally {
                _state.update {
                    it.copy(isLoading = false)
                }
            }
        }
    }

    fun toggleLike(eventId: Long) {
        val event = findEvent(eventId) ?: return

        if (!pendingLikeEventIds.add(eventId)) {
            return
        }

        viewModelScope.launch {
            try {
                val updatedEvent = if (event.likedByMe) {
                    eventRepository.unlikeEvent(eventId)
                } else {
                    eventRepository.likeEvent(eventId)
                }

                replaceEvent(updatedEvent)
            } catch (exception: HttpException) {
                _state.update {
                    it.copy(
                        actionErrorMessageRes =
                            if (exception.code() == 401) {
                                R.string.sign_in_to_like
                            } else {
                                R.string.like_update_error
                            },
                    )
                }
            } catch (_: IOException) {
                _state.update {
                    it.copy(
                        actionErrorMessageRes = R.string.like_update_error,
                    )
                }
            } finally {
                pendingLikeEventIds.remove(eventId)
            }
        }
    }

    fun toggleParticipation(eventId: Long) {
        val event = findEvent(eventId) ?: return

        if (!pendingParticipationEventIds.add(eventId)) {
            return
        }

        viewModelScope.launch {
            try {
                val updatedEvent = if (event.participatedByMe) {
                    eventRepository.unparticipate(eventId)
                } else {
                    eventRepository.participate(eventId)
                }

                replaceEvent(updatedEvent)
            } catch (exception: HttpException) {
                _state.update {
                    it.copy(
                        actionErrorMessageRes =
                            if (exception.code() == 401) {
                                R.string.sign_in_to_participate
                            } else {
                                R.string.participation_update_error
                            },
                    )
                }
            } catch (_: IOException) {
                _state.update {
                    it.copy(
                        actionErrorMessageRes =
                            R.string.participation_update_error,
                    )
                }
            } finally {
                pendingParticipationEventIds.remove(eventId)
            }
        }
    }
    fun deleteEvent(eventId: Long) {
        val event = findEvent(eventId) ?: return

        if (!event.ownedByMe) {
            return
        }

        viewModelScope.launch {
            try {
                eventRepository.deleteEvent(eventId)

                _state.update { currentState ->
                    currentState.copy(
                        events = currentState.events.filter {
                                currentEvent ->
                            currentEvent.id != eventId
                        },
                    )
                }
            } catch (exception: HttpException) {
                val messageRes =
                    if (exception.code() == 401) {
                        R.string.event_sign_in_required
                    } else {
                        R.string.event_delete_error
                    }

                _state.update {
                    it.copy(
                        actionErrorMessageRes = messageRes,
                    )
                }
            } catch (_: IOException) {
                _state.update {
                    it.copy(
                        actionErrorMessageRes =
                            R.string.network_error,
                    )
                }
            }
        }
    }
    fun consumeActionError() {
        _state.update {
            it.copy(actionErrorMessageRes = null)
        }
    }

    private fun findEvent(eventId: Long): Event? {
        return _state.value.events.firstOrNull { event ->
            event.id == eventId
        }
    }

    private fun replaceEvent(updatedEvent: Event) {
        _state.update { currentState ->
            currentState.copy(
                events = currentState.events.map { event ->
                    if (event.id == updatedEvent.id) {
                        updatedEvent
                    } else {
                        event
                    }
                },
            )
        }
    }
}
