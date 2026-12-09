package ru.netology.nework.ui.events

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import java.io.IOException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException
import ru.netology.nework.R
import ru.netology.nework.data.repository.EventRepository
import ru.netology.nework.domain.model.EventType

@HiltViewModel
class EventEditViewModel @Inject constructor(
    private val eventRepository: EventRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(
        EventEditUiState(),
    )

    val state: StateFlow<EventEditUiState> =
        _state.asStateFlow()

    fun loadEvent(eventId: Long) {
        if (eventId == 0L) {
            return
        }

        if (_state.value.eventId == eventId) {
            return
        }

        viewModelScope.launch {
            _state.update {
                it.copy(
                    eventId = eventId,
                    isLoading = true,
                    errorMessageRes = null,
                )
            }

            try {
                val event =
                    eventRepository.getEventById(eventId)

                val dateTimeParts = event.eventDate.split(
                    " ",
                    limit = 2,
                )

                _state.update {
                    it.copy(
                        eventId = event.id,
                        content = event.content,
                        type = event.type,
                        date = dateTimeParts
                            .getOrNull(0)
                            .orEmpty(),
                        time = dateTimeParts
                            .getOrNull(1)
                            .orEmpty(),
                        link = event.link.orEmpty(),
                    )
                }
            } catch (_: IOException) {
                showError(R.string.network_error)
            } catch (_: HttpException) {
                showError(R.string.event_load_error)
            } finally {
                _state.update {
                    it.copy(isLoading = false)
                }
            }
        }
    }

    fun onContentChange(value: String) {
        _state.update {
            it.copy(
                content = value,
                showContentError = false,
                errorMessageRes = null,
            )
        }
    }

    fun onTypeChange(value: EventType) {
        _state.update {
            it.copy(type = value)
        }
    }

    fun onDateChange(value: String) {
        _state.update {
            it.copy(
                date = value,
                showDateError = false,
                errorMessageRes = null,
            )
        }
    }

    fun onTimeChange(value: String) {
        _state.update {
            it.copy(
                time = value,
                showTimeError = false,
                errorMessageRes = null,
            )
        }
    }

    fun onLinkChange(value: String) {
        _state.update {
            it.copy(
                link = value,
                errorMessageRes = null,
            )
        }
    }

    fun saveEvent(
        onSuccess: () -> Unit,
    ) {
        val currentState = _state.value

        val contentInvalid =
            currentState.content.isBlank()

        val dateInvalid =
            !isValidDate(currentState.date)

        val timeInvalid =
            !isValidTime(currentState.time)

        if (
            contentInvalid ||
            dateInvalid ||
            timeInvalid
        ) {
            _state.update {
                it.copy(
                    showContentError = contentInvalid,
                    showDateError = dateInvalid,
                    showTimeError = timeInvalid,
                )
            }

            return
        }

        if (
            currentState.isLoading ||
            currentState.isSaving
        ) {
            return
        }

        val apiDateTime = toApiDateTime(
            date = currentState.date,
            time = currentState.time,
        ) ?: return

        viewModelScope.launch {
            _state.update {
                it.copy(
                    isSaving = true,
                    errorMessageRes = null,
                )
            }

            try {
                eventRepository.saveEvent(
                    eventId = currentState.eventId,
                    content =
                        currentState.content.trim(),
                    datetime = apiDateTime,
                    type = currentState.type,
                    link = currentState.link
                        .trim()
                        .ifBlank { null },
                )

                onSuccess()
            } catch (exception: HttpException) {
                val messageRes =
                    if (exception.code() == 401) {
                        R.string.event_sign_in_required
                    } else {
                        R.string.event_save_error
                    }

                showError(messageRes)
            } catch (_: IOException) {
                showError(R.string.network_error)
            } finally {
                _state.update {
                    it.copy(isSaving = false)
                }
            }
        }
    }

    fun consumeError() {
        _state.update {
            it.copy(errorMessageRes = null)
        }
    }

    private fun showError(messageRes: Int) {
        _state.update {
            it.copy(errorMessageRes = messageRes)
        }
    }

    private fun isValidDate(value: String): Boolean {
        return parseDateTime(
            date = value,
            time = "00:00",
        ) != null
    }

    private fun isValidTime(value: String): Boolean {
        return parseDateTime(
            date = "01.01.2026",
            time = value,
        ) != null
    }

    private fun toApiDateTime(
        date: String,
        time: String,
    ): String? {
        val parsedDate = parseDateTime(
            date = date,
            time = time,
        ) ?: return null

        val outputFormat = SimpleDateFormat(
            "yyyy-MM-dd'T'HH:mm:ss.SSSXXX",
            Locale.ROOT,
        )

        return outputFormat.format(parsedDate)
    }

    private fun parseDateTime(
        date: String,
        time: String,
    ): Date? {
        return runCatching {
            SimpleDateFormat(
                "dd.MM.yyyy HH:mm",
                Locale.ROOT,
            ).apply {
                isLenient = false
            }.parse("$date $time")
        }.getOrNull()
    }
}