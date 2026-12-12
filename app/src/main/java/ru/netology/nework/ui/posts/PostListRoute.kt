package ru.netology.nework.ui.posts

import android.content.Intent
import android.widget.Toast
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import ru.netology.nework.R

@Composable
fun PostListRoute(
    onPostClick: (Long) -> Unit = {},
    onAddClick: () -> Unit = {},
    onEditClick: (Long) -> Unit = {},
    viewModel: PostViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    val context = LocalContext.current
    val shareChooserTitle = stringResource(R.string.share_post)

    var postIdPendingDelete by rememberSaveable {
        mutableStateOf<Long?>(null)
    }

    LaunchedEffect(Unit) {
        viewModel.loadPosts()
    }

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
        onShareClick = { postId ->
            state.posts
                .firstOrNull { post ->
                    post.id == postId
                }
                ?.let { post ->
                    val sendIntent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"

                        putExtra(
                            Intent.EXTRA_TEXT,
                            buildString {
                                append(post.author)
                                append("\n\n")
                                append(post.content)

                                if (!post.link.isNullOrBlank()) {
                                    append("\n\n")
                                    append(post.link)
                                }
                            },
                        )
                    }

                    val chooserIntent = Intent.createChooser(
                        sendIntent,
                        shareChooserTitle,
                    )

                    context.startActivity(chooserIntent)
                }
        },
        onEditClick = onEditClick,
        onDeleteClick = { postId ->
            postIdPendingDelete = postId
        },
        onAddClick = onAddClick,
        onRetryClick = viewModel::loadPosts,
    )

    if (postIdPendingDelete != null) {
        AlertDialog(
            onDismissRequest = {
                postIdPendingDelete = null
            },
            icon = {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = null,
                )
            },
            title = {
                Text(
                    text = stringResource(
                        R.string.delete_post_title,
                    ),
                )
            },
            text = {
                Text(
                    text = stringResource(
                        R.string.delete_post_message,
                    ),
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        val postId = postIdPendingDelete
                        postIdPendingDelete = null

                        if (postId != null) {
                            viewModel.deletePost(postId)
                        }
                    },
                ) {
                    Text(
                        text = stringResource(
                            R.string.delete_post,
                        ),
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        postIdPendingDelete = null
                    },
                ) {
                    Text(
                        text = stringResource(
                            R.string.cancel,
                        ),
                    )
                }
            },
        )
    }
}