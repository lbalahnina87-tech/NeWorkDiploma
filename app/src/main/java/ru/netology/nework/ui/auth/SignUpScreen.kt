package ru.netology.nework.ui.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.netology.nework.R
import ru.netology.nework.ui.theme.NeWorkTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignUpScreen(
    state: SignUpUiState,
    onNameChange: (String) -> Unit,
    onLoginChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onRepeatPasswordChange: (String) -> Unit,
    onPasswordVisibilityChange: () -> Unit,
    onRepeatPasswordVisibilityChange: () -> Unit,
    onBackClick: () -> Unit,
    onSignUpClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(text = stringResource(R.string.registration))
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector =
                                Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription =
                                stringResource(R.string.back),
                        )
                    }
                },
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState())
                .imePadding(),
            verticalArrangement = Arrangement.Center,
        ) {
            OutlinedTextField(
                value = state.name,
                onValueChange = onNameChange,
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text(text = stringResource(R.string.name))
                },
                singleLine = true,
                isError = state.showErrors && state.name.isBlank(),
                supportingText = {
                    if (state.showErrors && state.name.isBlank()) {
                        Text(text = stringResource(R.string.required_field))
                    }
                },
                keyboardOptions = KeyboardOptions(
                    imeAction = ImeAction.Next,
                ),
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = state.login,
                onValueChange = onLoginChange,
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text(text = stringResource(R.string.login))
                },
                singleLine = true,
                isError = state.showErrors && state.login.isBlank(),
                supportingText = {
                    if (state.showErrors && state.login.isBlank()) {
                        Text(text = stringResource(R.string.required_field))
                    }
                },
                keyboardOptions = KeyboardOptions(
                    imeAction = ImeAction.Next,
                ),
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = state.password,
                onValueChange = onPasswordChange,
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text(text = stringResource(R.string.password))
                },
                singleLine = true,
                isError = state.showErrors && state.password.isBlank(),
                supportingText = {
                    if (state.showErrors && state.password.isBlank()) {
                        Text(text = stringResource(R.string.required_field))
                    }
                },
                visualTransformation = if (state.passwordVisible) {
                    VisualTransformation.None
                } else {
                    PasswordVisualTransformation()
                },
                trailingIcon = {
                    IconButton(
                        onClick = onPasswordVisibilityChange,
                    ) {
                        Icon(
                            imageVector = if (state.passwordVisible) {
                                Icons.Default.VisibilityOff
                            } else {
                                Icons.Default.Visibility
                            },
                            contentDescription = stringResource(
                                if (state.passwordVisible) {
                                    R.string.hide_password
                                } else {
                                    R.string.show_password
                                },
                            ),
                        )
                    }
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Next,
                ),
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = state.repeatPassword,
                onValueChange = onRepeatPasswordChange,
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text(text = stringResource(R.string.repeat_password))
                },
                singleLine = true,
                isError = state.showErrors &&
                        (
                                state.repeatPassword.isBlank() ||
                                        !state.passwordsMatch
                                ),
                supportingText = {
                    if (state.showErrors) {
                        when {
                            state.repeatPassword.isBlank() -> {
                                Text(
                                    text = stringResource(
                                        R.string.required_field,
                                    ),
                                )
                            }

                            !state.passwordsMatch -> {
                                Text(
                                    text = stringResource(
                                        R.string.passwords_do_not_match,
                                    ),
                                )
                            }
                        }
                    }
                },
                visualTransformation =
                    if (state.repeatPasswordVisible) {
                        VisualTransformation.None
                    } else {
                        PasswordVisualTransformation()
                    },
                trailingIcon = {
                    IconButton(
                        onClick = onRepeatPasswordVisibilityChange,
                    ) {
                        Icon(
                            imageVector =
                                if (state.repeatPasswordVisible) {
                                    Icons.Default.VisibilityOff
                                } else {
                                    Icons.Default.Visibility
                                },
                            contentDescription = stringResource(
                                if (state.repeatPasswordVisible) {
                                    R.string.hide_password
                                } else {
                                    R.string.show_password
                                },
                            ),
                        )
                    }
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Done,
                ),
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onSignUpClick,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(text = stringResource(R.string.create_account))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SignUpScreenPreview() {
    NeWorkTheme {
        SignUpScreen(
            state = SignUpUiState(
                name = "Иван Иванов",
                login = "ivan",
                password = "123456",
                repeatPassword = "123456",
            ),
            onNameChange = {},
            onLoginChange = {},
            onPasswordChange = {},
            onRepeatPasswordChange = {},
            onPasswordVisibilityChange = {},
            onRepeatPasswordVisibilityChange = {},
            onBackClick = {},
            onSignUpClick = {},
        )
    }
}