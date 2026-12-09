package ru.netology.nework.ui.navigation

object JobDestination {

    const val JobIdArg = "jobId"

    const val EditorRoute = "job/edit/{$JobIdArg}"

    fun editorRoute(jobId: Long = 0L): String {
        return "job/edit/$jobId"
    }
}