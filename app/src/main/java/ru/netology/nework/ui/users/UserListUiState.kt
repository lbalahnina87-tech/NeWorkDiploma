package ru.netology.nework.ui.users

import ru.netology.nework.domain.model.User

data class UserListUiState(
    val users: List<User> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessageRes: Int? = null,
)