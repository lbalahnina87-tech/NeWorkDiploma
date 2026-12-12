package ru.netology.nework.ui.profile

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
import ru.netology.nework.data.repository.JobRepository
import ru.netology.nework.data.repository.UserRepository

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val jobRepository: JobRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(
        ProfileUiState(),
    )

    val state: StateFlow<ProfileUiState> =
        _state.asStateFlow()

    fun loadProfile(
        userId: Long,
    ) {
        loadUser(userId)
        loadJobs()
    }

    fun retryUser(
        userId: Long,
    ) {
        loadUser(userId)
    }

    fun retryJobs() {
        loadJobs()
    }

    private fun loadUser(
        userId: Long,
    ) {
        if (
            userId == 0L ||
            _state.value.isUserLoading
        ) {
            return
        }

        viewModelScope.launch {
            _state.update {
                it.copy(
                    isUserLoading = true,
                    userErrorMessageRes = null,
                )
            }

            try {
                val user =
                    userRepository.getUserById(userId)

                _state.update {
                    it.copy(user = user)
                }
            } catch (_: IOException) {
                _state.update {
                    it.copy(
                        userErrorMessageRes =
                            R.string.network_error,
                    )
                }
            } catch (_: HttpException) {
                _state.update {
                    it.copy(
                        userErrorMessageRes =
                            R.string.user_load_error,
                    )
                }
            } finally {
                _state.update {
                    it.copy(isUserLoading = false)
                }
            }
        }
    }

    private fun loadJobs() {
        if (_state.value.isJobsLoading) {
            return
        }

        viewModelScope.launch {
            _state.update {
                it.copy(
                    isJobsLoading = true,
                    jobsErrorMessageRes = null,
                )
            }

            try {
                val jobs = jobRepository.getMyJobs()

                _state.update {
                    it.copy(jobs = jobs)
                }
            } catch (_: IOException) {
                _state.update {
                    it.copy(
                        jobsErrorMessageRes =
                            R.string.network_error,
                    )
                }
            } catch (exception: HttpException) {
                val messageRes =
                    if (exception.code() == 401) {
                        R.string.sign_in_required
                    } else {
                        R.string.jobs_load_error
                    }

                _state.update {
                    it.copy(
                        jobsErrorMessageRes = messageRes,
                    )
                }
            } finally {
                _state.update {
                    it.copy(isJobsLoading = false)
                }
            }
        }
    }
    fun refreshJobs() {
        loadJobs()
    }

    fun deleteJob(jobId: Long) {
        if (_state.value.isJobsLoading) {
            return
        }

        viewModelScope.launch {
            _state.update {
                it.copy(
                    isJobsLoading = true,
                    actionErrorMessageRes = null,
                )
            }

            try {
                jobRepository.deleteJob(jobId)

                val jobs = jobRepository.getMyJobs()

                _state.update {
                    it.copy(jobs = jobs)
                }
            } catch (_: IOException) {
                _state.update {
                    it.copy(
                        actionErrorMessageRes =
                            R.string.job_delete_error,
                    )
                }
            } catch (_: HttpException) {
                _state.update {
                    it.copy(
                        actionErrorMessageRes =
                            R.string.job_delete_error,
                    )
                }
            } finally {
                _state.update {
                    it.copy(isJobsLoading = false)
                }
            }
        }
    }
    fun consumeActionError() {
        _state.update {
            it.copy(actionErrorMessageRes = null)
        }
    }
}