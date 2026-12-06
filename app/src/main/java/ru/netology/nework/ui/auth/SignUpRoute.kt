package ru.netology.nework.ui.auth

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel

@Composable
fun SignUpRoute(
    onBackClick: () -> Unit,
    onSignUpSuccess: () -> Unit,
    viewModel: SignUpViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(state.errorMessageRes) {
        state.errorMessageRes?.let { messageRes ->
            Toast.makeText(
                context,
                messageRes,
                Toast.LENGTH_LONG,
            ).show()

            viewModel.consumeError()
        }
    }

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
            viewModel.signUp(
                onSuccess = onSignUpSuccess,
            )
        },
    )
}