package ru.netology.nework.ui.auth

import androidx.annotation.StringRes

data class SignUpUiState(
    val name: String = "",
    val login: String = "",
    val password: String = "",
    val repeatPassword: String = "",
    val passwordVisible: Boolean = false,
    val repeatPasswordVisible: Boolean = false,
    val showErrors: Boolean = false,
    val isLoading: Boolean = false,
    @StringRes val errorMessageRes: Int? = null,
) {
    val passwordsMatch: Boolean
        get() = password == repeatPassword

    val isFormValid: Boolean
        get() = name.isNotBlank() &&
                login.isNotBlank() &&
                password.isNotBlank() &&
                repeatPassword.isNotBlank() &&
                passwordsMatch
}