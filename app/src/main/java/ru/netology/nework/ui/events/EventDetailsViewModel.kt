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

@HiltViewModel
class EventDetailsViewModel @Inject constructor(
    private val eventRepository: EventRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(
        EventDetailsUiState(),
    )

    val state: StateFlow<EventDetailsUiState> =
        _state.asStateFlow()

    private var likeRequestInProgress = false
    private var participationRequestInProgress = false

    fun loadEvent(eventId: Long) {
        if (eventId == 0L || _state.value.isLoading) {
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
                val event =
                    eventRepository.getEventById(eventId)

                _state.update {
                    it.copy(event = event)
                }
            } catch (_: IOException) {
                _state.update {
                    it.copy(
                        errorMessageRes =
                            R.string.network_error,
                    )
                }
            } catch (_: HttpException) {
                _state.update {
                    it.copy(
                        errorMessageRes =
                            R.string.event_load_error,
                    )
                }
            } finally {
                _state.update {
                    it.copy(isLoading = false)
                }
            }
        }
    }

    fun toggleLike() {
        val event = _state.value.event ?: return

        if (likeRequestInProgress) {
            return
        }

        likeRequestInProgress = true

        viewModelScope.launch {
            try {
                val updatedEvent =
                    if (event.likedByMe) {
                        eventRepository.unlikeEvent(
                            event.id,
                        )
                    } else {
                        eventRepository.likeEvent(
                            event.id,
                        )
                    }

                _state.update {
                    it.copy(event = updatedEvent)
                }
            } catch (exception: HttpException) {
                val messageRes =
                    if (exception.code() == 401) {
                        R.string.sign_in_to_like
                    } else {
                        R.string.like_update_error
                    }

                showActionError(messageRes)
            } catch (_: IOException) {
                showActionError(
                    R.string.like_update_error,
                )
            } finally {
                likeRequestInProgress = false
            }
        }
    }

    fun toggleParticipation() {
        val event = _state.value.event ?: return

        if (participationRequestInProgress) {
            return
        }

        participationRequestInProgress = true

        viewModelScope.launch {
            try {
                val updatedEvent =
                    if (event.participatedByMe) {
                        eventRepository.unparticipate(
                            event.id,
                        )
                    } else {
                        eventRepository.participate(
                            event.id,
                        )
                    }

                _state.update {
                    it.copy(event = updatedEvent)
                }
            } catch (exception: HttpException) {
                val messageRes =
                    if (exception.code() == 401) {
                        R.string.sign_in_to_participate
                    } else {
                        R.string.participation_update_error
                    }

                showActionError(messageRes)
            } catch (_: IOException) {
                showActionError(
                    R.string.participation_update_error,
                )
            } finally {
                participationRequestInProgress = false
            }
        }
    }

    fun consumeActionError() {
        _state.update {
            it.copy(actionErrorMessageRes = null)
        }
    }

    private fun showActionError(
        messageRes: Int,
    ) {
        _state.update {
            it.copy(
                actionErrorMessageRes = messageRes,
            )
        }
    }
}