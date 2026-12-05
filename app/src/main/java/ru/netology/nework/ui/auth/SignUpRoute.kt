package ru.netology.nework.ui.auth

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun SignUpRoute(
    onBackClick: () -> Unit,
    onSignUp: (
        name: String,
        login: String,
        password: String,
    ) -> Unit,
    viewModel: SignUpViewModel = viewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    SignUpScreen(
        state = state,
        onNameChange = viewModel::onNameChange,
        onLoginChange = viewModel::onLoginChange,
        onPasswordChange = viewModel::onPasswordChange,
        onRepeatPasswordChange =
            viewModel::onRepeatPasswordChange,
        onPasswordVisibilityChange =
            viewModel::onPasswordVisibilityChange,
        onRepeatPasswordVisibilityChange =
            viewModel::onRepeatPasswordVisibilityChange,
        onBackClick = onBackClick,
        onSignUpClick = {
            if (viewModel.validate()) {
                onSignUp(
                    state.name.trim(),
                    state.login.trim(),
                    state.password,
                )
            }
        },
    )
}