package ru.netology.nework.ui.posts

import ru.netology.nework.domain.model.Post

data class PostDetailsUiState(
    val post: Post? = null,
    val isLoading: Boolean = false,
    val errorMessageRes: Int? = null,
    val actionErrorMessageRes: Int? = null,
)