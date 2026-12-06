package ru.netology.nework.ui.posts

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun PostListRoute(
    onPostClick: (Long) -> Unit = {},
    onAddClick: () -> Unit = {},
    onShareClick: (Long) -> Unit = {},
    onMenuClick: (Long) -> Unit = {},
    viewModel: PostViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(state.actionErrorMessageRes) {
        state.actionErrorMessageRes?.let { messageRes ->
            Toast.makeText(
                context,
                messageRes,
                Toast.LENGTH_LONG,
            ).show()

            viewModel.consumeActionError()
        }
    }

    PostListScreen(
        state = state,
        onPostClick = onPostClick,
        onLikeClick = viewModel::toggleLike,
        onShareClick = onShareClick,
        onMenuClick = onMenuClick,
        onAddClick = onAddClick,
        onRetryClick = viewModel::loadPosts,
    )
}