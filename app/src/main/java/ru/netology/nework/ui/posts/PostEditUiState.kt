package ru.netology.nework.ui.posts

data class PostEditUiState(
    val postId: Long = 0,
    val content: String = "",
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val showContentError: Boolean = false,
    val errorMessageRes: Int? = null,
) {
    val isEditing: Boolean
        get() = postId != 0L

    val canSave: Boolean
        get() = content.isNotBlank() &&
                !isLoading &&
                !isSaving
}