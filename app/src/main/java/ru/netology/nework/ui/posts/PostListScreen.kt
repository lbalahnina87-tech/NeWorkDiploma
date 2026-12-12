package ru.netology.nework.ui.posts

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.netology.nework.R
import ru.netology.nework.domain.model.Post
import ru.netology.nework.ui.theme.NeWorkTheme

@Composable
fun PostListScreen(
    state: PostListUiState,
    onPostClick: (Long) -> Unit,
    onLikeClick: (Long) -> Unit,
    onShareClick: (Long) -> Unit,
    onEditClick: (Long) -> Unit,
    onDeleteClick: (Long) -> Unit,
    onAddClick: () -> Unit,
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val errorMessageRes = state.errorMessageRes

    Box(
        modifier = modifier.fillMaxSize(),
    ) {
        when {
            state.isLoading && state.posts.isEmpty() -> {
                CircularProgressIndicator(
                    modifier = Modifier.align(
                        Alignment.Center,
                    ),
                )
            }

            errorMessageRes != null &&
                    state.posts.isEmpty() -> {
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

            state.posts.isEmpty() -> {
                Text(
                    text = stringResource(
                        R.string.posts_empty,
                    ),
                    modifier = Modifier.align(
                        Alignment.Center,
                    ),
                )
            }

            else -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(
                        start = 8.dp,
                        top = 8.dp,
                        end = 8.dp,
                        bottom = 88.dp,
                    ),
                    verticalArrangement =
                        Arrangement.spacedBy(8.dp),
                ) {
                    items(
                        items = state.posts,
                        key = { post -> post.id },
                    ) { post ->
                        PostCard(
                            author = post.author,
                            published = post.published,
                            content = post.content,
                            link = post.link,
                            attachment = post.attachment,
                            likedByMe = post.likedByMe,
                            likes = post.likes,
                            ownedByMe = post.ownedByMe,
                            onLikeClick = {
                                onLikeClick(post.id)
                            },
                            onShareClick = {
                                onShareClick(post.id)
                            },
                            onEditClick = {
                                onEditClick(post.id)
                            },
                            onDeleteClick = {
                                onDeleteClick(post.id)
                            },
                            modifier = Modifier.clickable {
                                onPostClick(post.id)
                            },
                        )
                    }
                }
            }
        }

        FloatingActionButton(
            onClick = onAddClick,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp),
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = stringResource(
                    R.string.add_post,
                ),
            )
        }
    }
}

private val previewPosts = listOf(
    Post(
        id = 1,
        author = "Leo Lipshutz",
        published = "21.02.2022 14:23",
        content = "Шляпа — это головной убор, который носили " +
                "в Древней Греции. В наше время шляпы носят " +
                "для защиты от солнца или просто для красоты.",
        likedByMe = true,
        likes = 1500,
    ),
    Post(
        id = 2,
        author = "Lydia Westervelt",
        published = "11.05.2022 11:21",
        content = "Слушайте, а как вы относитесь к тому, " +
                "чтобы собраться большой компанией и поиграть " +
                "в настольные игры?",
        likedByMe = false,
        likes = 2,
    ),
)

@Preview(
    name = "Список публикаций",
    showBackground = true,
    backgroundColor = 0xFFFEF7FF,
)
@Composable
private fun PostListScreenPreview() {
    NeWorkTheme {
        PostListScreen(
            state = PostListUiState(
                posts = previewPosts,
            ),
            onPostClick = {},
            onLikeClick = {},
            onShareClick = {},
            onEditClick = {},
            onDeleteClick = {},
            onAddClick = {},
            onRetryClick = {},
        )
    }
}