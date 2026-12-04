package ru.netology.nework.ui.auth

data class SignInUiState(
    val login: String = "",
    val password: String = "",
    val passwordVisible: Boolean = false,
    val isLoading: Boolean = false,
)