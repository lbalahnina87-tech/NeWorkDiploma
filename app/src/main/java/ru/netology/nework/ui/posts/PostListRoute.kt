package ru.netology.nework.ui.posts

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun PostListRoute(
    onPostClick: (Long) -> Unit = {},
    onAddClick: () -> Unit = {},
    onShareClick: (Long) -> Unit = {},
    onMenuClick: (Long) -> Unit = {},
    viewModel: PostViewModel = viewModel(),
) {
    val state = viewModel.state.collectAsState().value

    PostListScreen(
        state = state,
        onPostClick = onPostClick,
        onLikeClick = viewModel::toggleLike,
        onShareClick = onShareClick,
        onMenuClick = onMenuClick,
        onAddClick = onAddClick,
    )
}