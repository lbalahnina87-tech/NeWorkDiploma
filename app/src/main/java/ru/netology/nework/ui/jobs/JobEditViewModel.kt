package ru.netology.nework.ui.jobs

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import java.io.IOException
import java.text.SimpleDateFormat
import java.util.Locale
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException
import ru.netology.nework.R

import ru.netology.nework.data.repository.JobRepository

@HiltViewModel
class JobEditViewModel @Inject constructor(
    private val repository: JobRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(JobEditUiState())
    val state = _state.asStateFlow()

    private var loadedJobId: Long? = null

    fun loadJob(jobId: Long) {
        if (jobId == 0L) {
            loadedJobId = 0L
            _state.value = JobEditUiState()
            return
        }

        if (loadedJobId == jobId) {
            return
        }

        loadedJobId = jobId

        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = true,
                    errorMessageRes = null,
                )
            }

            try {
                val job = repository
                    .getMyJobs()
                    .firstOrNull { it.id == jobId }

                if (job == null) {
                    _state.update {
                        it.copy(
                            isLoading = false,
                            errorMessageRes = R.string.job_load_error,
                        )
                    }
                    return@launch
                }

                _state.value = JobEditUiState(
                    id = job.id,
                    name = job.name,
                    position = job.position,
                    start = serverDateToUi(job.start),
                    finish = serverDateToUi(job.finish),
                    link = job.link.orEmpty(),
                )
            } catch (exception: IOException) {
                loadedJobId = null
                showLoadError()
            } catch (exception: HttpException) {
                loadedJobId = null
                showLoadError()
            }
        }
    }

    fun onNameChange(value: String) {
        _state.update {
            it.copy(
                name = value,
                nameHasError = false,
            )
        }
    }

    fun onPositionChange(value: String) {
        _state.update {
            it.copy(
                position = value,
                positionHasError = false,
            )
        }
    }

    fun onStartChange(value: String) {
        _state.update {
            it.copy(
                start = value,
                startHasError = false,
            )
        }
    }

    fun onFinishChange(value: String) {
        _state.update {
            it.copy(
                finish = value,
                finishHasError = false,
            )
        }
    }

    fun onLinkChange(value: String) {
        _state.update {
            it.copy(
                link = value,
                linkHasError = false,
            )
        }
    }

    fun saveJob(onSuccess: () -> Unit) {
        val current = _state.value

        val nameHasError = current.name.isBlank()
        val positionHasError = current.position.isBlank()
        val startHasError = !isValidDate(current.start)
        val finishHasError =
            current.finish.isNotBlank() &&
                    !isValidDate(current.finish)

        val linkHasError =
            current.link.isNotBlank() &&
                    !isValidLink(current.link)

        if (
            nameHasError ||
            positionHasError ||
            startHasError ||
            finishHasError ||
            linkHasError
        ) {
            _state.update {
                it.copy(
                    nameHasError = nameHasError,
                    positionHasError = positionHasError,
                    startHasError = startHasError,
                    finishHasError = finishHasError,
                    linkHasError = linkHasError,
                )
            }
            return
        }

        if (current.isSaving) {
            return
        }

        viewModelScope.launch {
            _state.update {
                it.copy(
                    isSaving = true,
                    errorMessageRes = null,
                )
            }

            try {
                repository.saveJob(
                    jobId = current.id,
                    name = current.name.trim(),
                    position = current.position.trim(),
                    start = uiDateToServer(current.start),
                    finish = current.finish
                        .takeIf { it.isNotBlank() }
                        ?.let(::uiDateToServer),
                    link = current.link
                        .trim()
                        .takeIf { it.isNotBlank() },
                )


                onSuccess()
            } catch (exception: IOException) {
                showSaveError()
            } catch (exception: HttpException) {
                showSaveError()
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

    private fun showLoadError() {
        _state.update {
            it.copy(
                isLoading = false,
                errorMessageRes = R.string.job_load_error,
            )
        }
    }

    private fun showSaveError() {
        _state.update {
            it.copy(errorMessageRes = R.string.job_save_error)
        }
    }

    private fun isValidDate(value: String): Boolean {
        if (value.isBlank()) {
            return false
        }

        return runCatching {
            SimpleDateFormat(
                "dd.MM.yyyy",
                Locale.getDefault(),
            ).apply {
                isLenient = false
            }.parse(value)
        }.getOrNull() != null
    }

    private fun isValidLink(value: String): Boolean {
        return value.startsWith("https://") ||
                value.startsWith("http://")
    }

    private fun uiDateToServer(value: String): String {
        val parts = value.split(".")

        val day = parts[0]
        val month = parts[1]
        val year = parts[2]

        return "${year}-${month}-${day}T00:00:00.000Z"
    }

    private fun serverDateToUi(value: String?): String {
        if (value.isNullOrBlank()) {
            return ""
        }

        val datePart = value.take(10)
        val parts = datePart.split("-")

        if (parts.size != 3) {
            return value
        }

        return "${parts[2]}.${parts[1]}.${parts[0]}"
    }
}