package ru.netology.nework.ui.users

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.netology.nework.R
import ru.netology.nework.domain.model.User
import ru.netology.nework.ui.theme.NeWorkTheme

@Composable
fun UserListScreen(
    state: UserListUiState,
    onUserClick: (Long) -> Unit,
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val errorMessageRes = state.errorMessageRes

    Box(
        modifier = modifier.fillMaxSize(),
    ) {
        when {
            state.isLoading &&
                    state.users.isEmpty() -> {
                CircularProgressIndicator(
                    modifier = Modifier.align(
                        Alignment.Center,
                    ),
                )
            }

            errorMessageRes != null &&
                    state.users.isEmpty() -> {
                Column(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(24.dp),
                    horizontalAlignment =
                        Alignment.CenterHorizontally,
                    verticalArrangement =
                        Arrangement.spacedBy(16.dp),
                ) {
                    Text(
                        text = stringResource(
                            errorMessageRes,
                        ),
                    )

                    Button(
                        onClick = onRetryClick,
                    ) {
                        Text(
                            text = stringResource(
                                R.string.retry,
                            ),
                        )
                    }
                }
            }

            state.users.isEmpty() -> {
                Text(
                    text = stringResource(
                        R.string.users_empty,
                    ),
                    modifier = Modifier.align(
                        Alignment.Center,
                    ),
                )
            }

            else -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding =
                        PaddingValues(8.dp),
                    verticalArrangement =
                        Arrangement.spacedBy(8.dp),
                ) {
                    items(
                        items = state.users,
                        key = { user -> user.id },
                    ) { user ->
                        UserCard(
                            name = user.name,
                            login = user.login,
                            avatarUrl = user.avatar,
                            onClick = {
                                onUserClick(user.id)
                            },
                        )
                    }
                }
            }
        }
    }
}

private val previewUsers = listOf(
    User(
        id = 1,
        name = "Adison Levin",
        login = "jgummerao",
    ),
    User(
        id = 2,
        name = "Livia Donin",
        login = "spinuiury",
    ),
    User(
        id = 3,
        name = "Lydia Westervelt",
        login = "lbragancaox",
    ),
    User(
        id = 4,
        name = "Kaylynn Mango",
        login = "smorrill8l",
    ),
    User(
        id = 5,
        name = "Leo Lipshutz",
        login = "tokenny8q",
    ),
)

@Preview(
    name = "Список пользователей",
    showBackground = true,
    backgroundColor = 0xFFFEF7FF,
)
@Composable
private fun UserListScreenPreview() {
    NeWorkTheme {
        UserListScreen(
            state = UserListUiState(
                users = previewUsers,
            ),
            onUserClick = {},
            onRetryClick = {},
        )
    }
}

@Preview(
    name = "Загрузка пользователей",
    showBackground = true,
    backgroundColor = 0xFFFEF7FF,
)
@Composable
private fun UserListLoadingPreview() {
    NeWorkTheme {
        UserListScreen(
            state = UserListUiState(
                isLoading = true,
            ),
            onUserClick = {},
            onRetryClick = {},
        )
    }
}

@Preview(
    name = "Ошибка загрузки пользователей",
    showBackground = true,
    backgroundColor = 0xFFFEF7FF,
)
@Composable
private fun UserListErrorPreview() {
    NeWorkTheme {
        UserListScreen(
            state = UserListUiState(
                errorMessageRes =
                    R.string.users_load_error,
            ),
            onUserClick = {},
            onRetryClick = {},
        )
    }
}