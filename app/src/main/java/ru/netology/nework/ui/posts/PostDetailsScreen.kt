package ru.netology.nework.ui.posts

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.netology.nework.R
import ru.netology.nework.domain.model.Post
import ru.netology.nework.ui.theme.NeWorkTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostDetailsScreen(
    state: PostDetailsUiState,
    onBackClick: () -> Unit,
    onLikeClick: () -> Unit,
    onShareClick: () -> Unit,
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(
                            R.string.post_details,
                        ),
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBackClick,
                    ) {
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
        PostDetailsContent(
            state = state,
            onLikeClick = onLikeClick,
            onShareClick = onShareClick,
            onRetryClick = onRetryClick,
            modifier = Modifier.padding(innerPadding),
        )
    }
}

@Composable
private fun PostDetailsContent(
    state: PostDetailsUiState,
    onLikeClick: () -> Unit,
    onShareClick: () -> Unit,
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val post = state.post
    val errorMessageRes = state.errorMessageRes

    Box(
        modifier = modifier.fillMaxSize(),
    ) {
        when {
            state.isLoading && post == null -> {
                CircularProgressIndicator(
                    modifier = Modifier.align(
                        Alignment.Center,
                    ),
                )
            }

            errorMessageRes != null &&
                    post == null -> {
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

            post == null -> {
                Text(
                    text = stringResource(
                        R.string.post_not_found,
                    ),
                    modifier = Modifier.align(
                        Alignment.Center,
                    ),
                )
            }

            else -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(
                            rememberScrollState(),
                        )
                        .padding(8.dp),
                ) {
                    PostCard(
                        author = post.author,
                        published = post.published,
                        content = post.content,
                        link = post.link,
                        attachment = post.attachment,
                        likedByMe = post.likedByMe,
                        likes = post.likes,

                        // Редактирование и удаление уже
                        // доступны в списке публикаций.
                        ownedByMe = false,

                        onLikeClick = onLikeClick,
                        onShareClick = onShareClick,
                        onEditClick = {},
                        onDeleteClick = {},
                    )
                }
            }
        }
    }
}

@Preview(
    name = "Подробности публикации",
    showBackground = true,
    backgroundColor = 0xFFFEF7FF,
)
@Composable
private fun PostDetailsScreenPreview() {
    NeWorkTheme {
        PostDetailsScreen(
            state = PostDetailsUiState(
                post = Post(
                    id = 1,
                    author = "Leo Lipshutz",
                    published = "21.02.2022 14:23",
                    content =
                        "Шляпа — это головной убор, " +
                                "который носили в Древней Греции. " +
                                "В наше время шляпы носят для " +
                                "защиты от солнца.",
                    likedByMe = true,
                    likes = 1500,
                    ownedByMe = true,
                ),
            ),
            onBackClick = {},
            onLikeClick = {},
            onShareClick = {},
            onRetryClick = {},
        )
    }
}