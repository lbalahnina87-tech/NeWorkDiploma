package ru.netology.nework.ui.navigation

sealed class AuthDestination(
    val route: String,
) {
    data object SignIn : AuthDestination(
        route = "sign_in",
    )

    data object SignUp : AuthDestination(
        route = "sign_up",
    )
}