package ru.netology.nework.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import java.io.IOException
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException
import ru.netology.nework.R
import ru.netology.nework.data.repository.AuthRepository

@HiltViewModel
class SignUpViewModel @Inject constructor(
    private val authRepository: AuthRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(SignUpUiState())
    val uiState = _uiState.asStateFlow()

    fun onNameChange(value: String) {
        _uiState.update {
            it.copy(
                name = value,
                showErrors = false,
                errorMessageRes = null,
            )
        }
    }

    fun onLoginChange(value: String) {
        _uiState.update {
            it.copy(
                login = value,
                showErrors = false,
                errorMessageRes = null,
            )
        }
    }

    fun onPasswordChange(value: String) {
        _uiState.update {
            it.copy(
                password = value,
                showErrors = false,
                errorMessageRes = null,
            )
        }
    }

    fun onRepeatPasswordChange(value: String) {
        _uiState.update {
            it.copy(
                repeatPassword = value,
                showErrors = false,
                errorMessageRes = null,
            )
        }
    }

    fun onPasswordVisibilityChange() {
        _uiState.update {
            it.copy(
                passwordVisible = !it.passwordVisible,
            )
        }
    }

    fun onRepeatPasswordVisibilityChange() {
        _uiState.update {
            it.copy(
                repeatPasswordVisible =
                    !it.repeatPasswordVisible,
            )
        }
    }

    fun signUp(
        onSuccess: () -> Unit,
    ) {
        val currentState = _uiState.value

        if (!currentState.isFormValid) {
            _uiState.update {
                it.copy(showErrors = true)
            }
            return
        }

        if (currentState.isLoading) {
            return
        }

        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    errorMessageRes = null,
                )
            }

            try {
                authRepository.signUp(
                    name = currentState.name.trim(),
                    login = currentState.login.trim(),
                    password = currentState.password,
                )

                onSuccess()
            } catch (exception: HttpException) {
                _uiState.update {
                    it.copy(
                        errorMessageRes =
                            if (exception.code() == 400) {
                                R.string.user_already_registered
                            } else {
                                R.string.server_error
                            },
                    )
                }
            } catch (exception: IOException) {
                _uiState.update {
                    it.copy(
                        errorMessageRes =
                            R.string.network_error,
                    )
                }
            } finally {
                _uiState.update {
                    it.copy(isLoading = false)
                }
            }
        }
    }

    fun consumeError() {
        _uiState.update {
            it.copy(errorMessageRes = null)
        }
    }
}