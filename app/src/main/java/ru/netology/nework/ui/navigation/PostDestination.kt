package ru.netology.nework.ui.navigation

object PostDestination {

    const val PostIdArg = "postId"

    const val EditorRoute =
        "post_editor/{$PostIdArg}"

    fun editorRoute(
        postId: Long = 0L,
    ): String {
        return "post_editor/$postId"
    }
}