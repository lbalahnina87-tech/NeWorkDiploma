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
import ru.netology.nework.data.repository.UserRepository

@HiltViewModel
class UserListViewModel @Inject constructor(
    private val userRepository: UserRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(
        UserListUiState(),
    )

    val state: StateFlow<UserListUiState> =
        _state.asStateFlow()

    fun loadUsers() {
        if (_state.value.isLoading) {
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
                val users = userRepository.getUsers()

                _state.update {
                    it.copy(users = users)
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
                            R.string.users_load_error,
                    )
                }
            } finally {
                _state.update {
                    it.copy(isLoading = false)
                }
            }
        }
    }
}