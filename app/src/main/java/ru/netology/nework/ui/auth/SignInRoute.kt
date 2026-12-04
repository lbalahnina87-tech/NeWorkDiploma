package ru.netology.nework.ui.auth

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun SignInRoute(
    onBackClick: () -> Unit,
    onSignUpClick: () -> Unit,
    onSignIn: (login: String, password: String) -> Unit,
    viewModel: SignInViewModel = viewModel(),
) {
    val state = viewModel.state.collectAsState().value

    SignInScreen(
        state = state,
        onLoginChange = viewModel::updateLogin,
        onPasswordChange = viewModel::updatePassword,
        onPasswordVisibilityClick = viewModel::togglePasswordVisibility,
        onSignInClick = {
            onSignIn(
                state.login,
                state.password,
            )
        },
        onSignUpClick = onSignUpClick,
        onBackClick = onBackClick,
    )
}