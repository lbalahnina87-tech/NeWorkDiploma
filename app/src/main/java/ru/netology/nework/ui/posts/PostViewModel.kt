package ru.netology.nework.ui.posts

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import ru.netology.nework.domain.model.Post

class PostViewModel : ViewModel() {

    private val _state = MutableStateFlow(
        PostListUiState(
            posts = initialPosts,
        ),
    )

    val state: StateFlow<PostListUiState> = _state.asStateFlow()

    fun toggleLike(postId: Long) {
        _state.update { currentState ->
            currentState.copy(
                posts = currentState.posts.map { post ->
                    if (post.id == postId) {
                        val newLikedByMe = !post.likedByMe

                        post.copy(
                            likedByMe = newLikedByMe,
                            likes = if (newLikedByMe) {
                                post.likes + 1
                            } else {
                                (post.likes - 1).coerceAtLeast(0)
                            },
                        )
                    } else {
                        post
                    }
                },
            )
        }
    }

    private companion object {

        val initialPosts = listOf(
            Post(
                id = 1,
                author = "Leo Lipshutz",
                published = "21.02.22 14:23",
                content = "Шляпа — это головной убор, который носили в Древней Греции. " +
                        "В наше время шляпы носят для защиты от солнца или просто для красоты.",
                likedByMe = true,
                likes = 1500,
            ),
            Post(
                id = 2,
                author = "Lydia Westervelt",
                published = "11.05.22 11:21",
                content = "Слушайте, а как вы относитесь к тому, чтобы собраться большой " +
                        "компанией и поиграть в настольные игры?",
                likedByMe = false,
                likes = 2,
            ),
            Post(
                id = 3,
                author = "Kaylynn Mango",
                published = "19.06.22 08:59",
                content = "Дайвинг — это увлекательный вид спорта и отдыха, который " +
                        "позволяет погрузиться под воду и увидеть удивительный подводный мир.",
                likedByMe = false,
                likes = 0,
            ),
        )
    }
}