package ru.netology.nework.ui.users

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun UserListRoute(
    onUserClick: (Long) -> Unit = {},
    viewModel: UserListViewModel = hiltViewModel(),
) {
    val state by
    viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.loadUsers()
    }

    UserListScreen(
        state = state,
        onUserClick = onUserClick,
        onRetryClick = viewModel::loadUsers,
    )
}