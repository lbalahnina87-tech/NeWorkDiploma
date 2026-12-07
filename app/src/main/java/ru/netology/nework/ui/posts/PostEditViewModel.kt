package ru.netology.nework.ui.posts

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
import ru.netology.nework.data.repository.PostRepository

@HiltViewModel
class PostEditViewModel @Inject constructor(
    private val postRepository: PostRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(PostEditUiState())
    val state: StateFlow<PostEditUiState> =
        _state.asStateFlow()

    fun loadPost(postId: Long) {
        if (postId == 0L) {
            return
        }

        if (_state.value.postId == postId) {
            return
        }

        viewModelScope.launch {
            _state.update {
                it.copy(
                    postId = postId,
                    isLoading = true,
                    errorMessageRes = null,
                )
            }

            try {
                val post = postRepository.getPostById(postId)

                _state.update {
                    it.copy(
                        postId = post.id,
                        content = post.content,
                    )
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
                            R.string.post_load_error,
                    )
                }
            } finally {
                _state.update {
                    it.copy(isLoading = false)
                }
            }
        }
    }

    fun onContentChange(value: String) {
        _state.update {
            it.copy(
                content = value,
                showContentError = false,
                errorMessageRes = null,
            )
        }
    }

    fun savePost(
        onSuccess: () -> Unit,
    ) {
        val currentState = _state.value

        if (currentState.content.isBlank()) {
            _state.update {
                it.copy(showContentError = true)
            }
            return
        }

        if (
            currentState.isLoading ||
            currentState.isSaving
        ) {
            return
        }

        viewModelScope.launch {
            _state.update {
                it.copy(
                    isSaving = true,
                    errorMessageRes = null,
                )
            }

            try {
                postRepository.savePost(
                    postId = currentState.postId,
                    content = currentState.content.trim(),
                )

                onSuccess()
            } catch (exception: HttpException) {
                val messageRes = if (exception.code() == 401) {
                    R.string.sign_in_required
                } else {
                    R.string.post_save_error
                }

                _state.update {
                    it.copy(errorMessageRes = messageRes)
                }
            } catch (_: IOException) {
                _state.update {
                    it.copy(
                        errorMessageRes =
                            R.string.network_error,
                    )
                }
            } finally {
                _state.update {
                    it.copy(isSaving = false)
                }
            }
        }
    }

    fun consumeError() {
        _state.update {
            it.copy(errorMessageRes = null)
        }
    }
}