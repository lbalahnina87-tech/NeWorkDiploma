package ru.netology.nework.ui.auth

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class SignUpViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(SignUpUiState())
    val uiState = _uiState.asStateFlow()

    fun onNameChange(value: String) {
        _uiState.update {
            it.copy(
                name = value,
                showErrors = false,
            )
        }
    }

    fun onLoginChange(value: String) {
        _uiState.update {
            it.copy(
                login = value,
                showErrors = false,
            )
        }
    }

    fun onPasswordChange(value: String) {
        _uiState.update {
            it.copy(
                password = value,
                showErrors = false,
            )
        }
    }

    fun onRepeatPasswordChange(value: String) {
        _uiState.update {
            it.copy(
                repeatPassword = value,
                showErrors = false,
            )
        }
    }

    fun onPasswordVisibilityChange() {
        _uiState.update {
            it.copy(passwordVisible = !it.passwordVisible)
        }
    }

    fun onRepeatPasswordVisibilityChange() {
        _uiState.update {
            it.copy(
                repeatPasswordVisible = !it.repeatPasswordVisible,
            )
        }
    }

    fun validate(): Boolean {
        _uiState.update {
            it.copy(showErrors = true)
        }

        return _uiState.value.isFormValid
    }
}