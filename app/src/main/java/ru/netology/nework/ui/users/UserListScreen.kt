package ru.netology.nework.ui.users

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
    modifier: Modifier = Modifier,
) {
    if (state.users.isEmpty()) {
        androidx.compose.foundation.layout.Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = stringResource(R.string.users_empty),
            )
        }
    } else {
        LazyColumn(
            modifier = modifier.fillMaxSize(),
            contentPadding = PaddingValues(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(
                items = state.users,
                key = { user -> user.id },
            ) { user ->
                UserCard(
                    name = user.name,
                    login = user.login,
                    onClick = {
                        onUserClick(user.id)
                    },
                )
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
    User(
        id = 6,
        name = "Vito Dobbs",
        login = "afruen83",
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
        )
    }
}