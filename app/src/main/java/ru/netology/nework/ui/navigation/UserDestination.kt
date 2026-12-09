package ru.netology.nework.ui.navigation

object UserDestination {

    const val UserIdArg = "userId"

    const val DetailsRoute =
        "user_details/{$UserIdArg}"

    fun detailsRoute(
        userId: Long,
    ): String {
        return "user_details/$userId"
    }
}