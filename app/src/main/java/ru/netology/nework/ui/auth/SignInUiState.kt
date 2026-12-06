package ru.netology.nework.ui.auth

import androidx.annotation.StringRes

data class SignInUiState(
    val login: String = "",
    val password: String = "",
    val passwordVisible: Boolean = false,
    val showErrors: Boolean = false,
    val isLoading: Boolean = false,
    @StringRes val errorMessageRes: Int? = null,
) {
    val isFormValid: Boolean
        get() = login.isNotBlank() && password.isNotBlank()
}