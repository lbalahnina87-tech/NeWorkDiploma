package ru.netology.nework.ui.profile

import ru.netology.nework.domain.model.Job
import ru.netology.nework.domain.model.User

data class ProfileUiState(
    val user: User? = null,
    val jobs: List<Job> = emptyList(),
    val isUserLoading: Boolean = false,
    val isJobsLoading: Boolean = false,
    val userErrorMessageRes: Int? = null,
    val jobsErrorMessageRes: Int? = null,
    val actionErrorMessageRes: Int? = null,
)
