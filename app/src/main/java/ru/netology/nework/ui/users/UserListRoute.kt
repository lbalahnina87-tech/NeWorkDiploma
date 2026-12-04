package ru.netology.nework.ui.users

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun UserListRoute(
    onUserClick: (Long) -> Unit = {},
    viewModel: UserListViewModel = viewModel(),
) {
    val state = viewModel.state.collectAsState().value

    UserListScreen(
        state = state,
        onUserClick = onUserClick,
    )
}