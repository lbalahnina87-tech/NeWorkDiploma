package ru.netology.nework.ui.posts

import ru.netology.nework.domain.model.Post

data class PostListUiState(
    val posts: List<Post> = emptyList(),
    val isLoading: Boolean = false,
)