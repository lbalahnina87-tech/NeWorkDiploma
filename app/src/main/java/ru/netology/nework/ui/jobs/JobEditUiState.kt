package ru.netology.nework.ui.jobs

data class JobEditUiState(
    val id: Long = 0L,
    val name: String = "",
    val position: String = "",
    val start: String = "",
    val finish: String = "",
    val link: String = "",
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val nameHasError: Boolean = false,
    val positionHasError: Boolean = false,
    val startHasError: Boolean = false,
    val finishHasError: Boolean = false,
    val linkHasError: Boolean = false,
    val errorMessageRes: Int? = null,
) {
    val isEditMode: Boolean
        get() = id != 0L
}