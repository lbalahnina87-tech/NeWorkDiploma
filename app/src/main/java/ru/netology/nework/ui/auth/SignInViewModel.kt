package ru.netology.nework.ui.auth

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class SignInViewModel : ViewModel() {

    private val _state = MutableStateFlow(SignInUiState())

    val state: StateFlow<SignInUiState> = _state.asStateFlow()

    fun updateLogin(login: String) {
        _state.update { currentState ->
            currentState.copy(
                login = login,
            )
        }
    }

    fun updatePassword(password: String) {
        _state.update { currentState ->
            currentState.copy(
                password = password,
            )
        }
    }

    fun togglePasswordVisibility() {
        _state.update { currentState ->
            currentState.copy(
                passwordVisible = !currentState.passwordVisible,
            )
        }
    }
}