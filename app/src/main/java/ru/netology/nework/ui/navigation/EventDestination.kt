package ru.netology.nework.ui.navigation

object EventDestination {

    const val EventIdArg = "eventId"

    const val EditorRoute =
        "event_editor/{$EventIdArg}"

    const val DetailsRoute =
        "event_details/{$EventIdArg}"

    fun editorRoute(
        eventId: Long = 0L,
    ): String {
        return "event_editor/$eventId"
    }

    fun detailsRoute(
        eventId: Long,
    ): String {
        return "event_details/$eventId"
    }
}