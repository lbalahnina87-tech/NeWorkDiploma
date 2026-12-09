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
class PostDetailsViewModel @Inject constructor(
    private val postRepository: PostRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(
        PostDetailsUiState(),
    )

    val state: StateFlow<PostDetailsUiState> =
        _state.asStateFlow()

    private var likeRequestInProgress = false

    fun loadPost(postId: Long) {
        if (postId == 0L || _state.value.isLoading) {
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
                val post =
                    postRepository.getPostById(postId)

                _state.update {
                    it.copy(post = post)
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

    fun toggleLike() {
        val post = _state.value.post ?: return

        if (likeRequestInProgress) {
            return
        }

        likeRequestInProgress = true

        viewModelScope.launch {
            try {
                val updatedPost =
                    if (post.likedByMe) {
                        postRepository.unlikePost(
                            post.id,
                        )
                    } else {
                        postRepository.likePost(
                            post.id,
                        )
                    }

                _state.update {
                    it.copy(post = updatedPost)
                }
            } catch (exception: HttpException) {
                val messageRes =
                    if (exception.code() == 401) {
                        R.string.sign_in_to_like
                    } else {
                        R.string.like_update_error
                    }

                showActionError(messageRes)
            } catch (_: IOException) {
                showActionError(
                    R.string.like_update_error,
                )
            } finally {
                likeRequestInProgress = false
            }
        }
    }

    fun consumeActionError() {
        _state.update {
            it.copy(actionErrorMessageRes = null)
        }
    }

    private fun showActionError(
        messageRes: Int,
    ) {
        _state.update {
            it.copy(
                actionErrorMessageRes = messageRes,
            )
        }
    }
}