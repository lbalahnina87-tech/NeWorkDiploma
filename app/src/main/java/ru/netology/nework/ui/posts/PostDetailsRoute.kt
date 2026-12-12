package ru.netology.nework.ui.posts

import android.content.Intent
import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import ru.netology.nework.R

@Composable
fun PostDetailsRoute(
    postId: Long,
    onBackClick: () -> Unit,
    viewModel: PostDetailsViewModel =
        hiltViewModel(),
) {
    val state by
    viewModel.state.collectAsStateWithLifecycle()

    val context = LocalContext.current

    val shareChooserTitle =
        stringResource(R.string.share_post)

    LaunchedEffect(postId) {
        viewModel.loadPost(postId)
    }

    LaunchedEffect(state.actionErrorMessageRes) {
        state.actionErrorMessageRes?.let {
                messageRes ->

            Toast.makeText(
                context,
                messageRes,
                Toast.LENGTH_LONG,
            ).show()

            viewModel.consumeActionError()
        }
    }

    PostDetailsScreen(
        state = state,
        onBackClick = onBackClick,
        onLikeClick = viewModel::toggleLike,
        onShareClick = {
            state.post?.let { post ->
                val sendIntent =
                    Intent(Intent.ACTION_SEND).apply {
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

                context.startActivity(
                    Intent.createChooser(
                        sendIntent,
                        shareChooserTitle,
                    ),
                )
            }
        },
        onRetryClick = {
            viewModel.loadPost(postId)
        },
    )
}