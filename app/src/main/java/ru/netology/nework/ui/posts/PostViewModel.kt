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
class PostViewModel @Inject constructor(
    private val postRepository: PostRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(PostListUiState())
    val state: StateFlow<PostListUiState> = _state.asStateFlow()

    private val pendingLikePostIds = mutableSetOf<Long>()



    fun loadPosts() {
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
                val posts = postRepository.getPosts()

                _state.update {
                    it.copy(posts = posts)
                }
            } catch (_: IOException) {
                _state.update {
                    it.copy(
                        errorMessageRes = R.string.network_error,
                    )
                }
            } catch (_: HttpException) {
                _state.update {
                    it.copy(
                        errorMessageRes = R.string.server_error,
                    )
                }
            } finally {
                _state.update {
                    it.copy(isLoading = false)
                }
            }
        }
    }

    fun toggleLike(postId: Long) {
        val post = _state.value.posts
            .firstOrNull { it.id == postId }
            ?: return

        // Защита от нескольких быстрых нажатий.
        if (!pendingLikePostIds.add(postId)) {
            return
        }

        viewModelScope.launch {
            try {
                val updatedPost = if (post.likedByMe) {
                    postRepository.unlikePost(postId)
                } else {
                    postRepository.likePost(postId)
                }

                _state.update { currentState ->
                    currentState.copy(
                        posts = currentState.posts.map { currentPost ->
                            if (currentPost.id == updatedPost.id) {
                                updatedPost
                            } else {
                                currentPost
                            }
                        },
                    )
                }
            } catch (exception: HttpException) {
                val messageRes = if (exception.code() == 401) {
                    R.string.sign_in_to_like
                } else {
                    R.string.like_update_error
                }

                _state.update {
                    it.copy(actionErrorMessageRes = messageRes)
                }
            } catch (_: IOException) {
                _state.update {
                    it.copy(
                        actionErrorMessageRes =
                            R.string.like_update_error,
                    )
                }
            } finally {
                pendingLikePostIds.remove(postId)
            }
        }
    }
    fun deletePost(postId: Long) {
        val post = _state.value.posts
            .firstOrNull { it.id == postId }
            ?: return

        if (!post.ownedByMe) {
            return
        }

        viewModelScope.launch {
            try {
                postRepository.deletePost(postId)

                _state.update { currentState ->
                    currentState.copy(
                        posts = currentState.posts.filter { currentPost ->
                            currentPost.id != postId
                        },
                    )
                }
            } catch (exception: HttpException) {
                val messageRes = if (exception.code() == 401) {
                    R.string.sign_in_required
                } else {
                    R.string.post_delete_error
                }

                _state.update {
                    it.copy(actionErrorMessageRes = messageRes)
                }
            } catch (_: IOException) {
                _state.update {
                    it.copy(
                        actionErrorMessageRes =
                            R.string.post_delete_error,
                    )
                }
            }
        }
    }
    fun consumeActionError() {
        _state.update {
            it.copy(actionErrorMessageRes = null)
        }
    }
}