package ru.netology.nework.ui.users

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
class UserDetailsViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val jobRepository: JobRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(
        UserDetailsUiState(),
    )

    val state: StateFlow<UserDetailsUiState> =
        _state.asStateFlow()

    fun loadUser(
        userId: Long,
    ) {
        if (userId == 0L || _state.value.isLoading) {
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
                val user =
                    userRepository.getUserById(userId)

                _state.update {
                    it.copy(user = user)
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
                            R.string.user_load_error,
                    )
                }
            } finally {
                _state.update {
                    it.copy(isLoading = false)
                }
            }
        }
    }

    fun loadJobs(
        userId: Long,
    ) {
        if (
            userId == 0L ||
            _state.value.isJobsLoading
        ) {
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
                val jobs =
                    jobRepository.getJobsByUserId(userId)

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
            } catch (_: HttpException) {
                _state.update {
                    it.copy(
                        jobsErrorMessageRes =
                            R.string.jobs_load_error,
                    )
                }
            } finally {
                _state.update {
                    it.copy(isJobsLoading = false)
                }
            }
        }
    }
}