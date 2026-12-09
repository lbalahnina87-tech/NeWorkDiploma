package ru.netology.nework.ui.users

import ru.netology.nework.domain.model.Job
import ru.netology.nework.domain.model.User

data class UserDetailsUiState(
    val user: User? = null,
    val jobs: List<Job> = emptyList(),
    val isLoading: Boolean = false,
    val isJobsLoading: Boolean = false,
    val errorMessageRes: Int? = null,
    val jobsErrorMessageRes: Int? = null,
)