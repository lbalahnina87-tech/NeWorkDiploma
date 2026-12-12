package ru.netology.nework.ui.posts

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.netology.nework.R
import ru.netology.nework.ui.theme.NeWorkTheme
import androidx.compose.material.icons.filled.Edit
import ru.netology.nework.domain.model.Attachment
import ru.netology.nework.ui.components.ExternalLinkText
import ru.netology.nework.ui.components.MediaAttachment

@Composable
fun PostCard(
    author: String,
    published: String,
    content: String,
    link: String?,
    attachment: Attachment?,
    likedByMe: Boolean,
    likes: Int,
    ownedByMe: Boolean,
    onLikeClick: () -> Unit,
    onShareClick: () -> Unit,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var menuExpanded by remember {
        mutableStateOf(false)
    }

    OutlinedCard(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.outline,
        ),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(
                            MaterialTheme.colorScheme.primary,
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = author.firstOrNull()
                            ?.uppercase()
                            ?: "?",
                        color =
                            MaterialTheme.colorScheme.onPrimary,
                    )
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 12.dp),
                ) {
                    Text(
                        text = author,
                        style =
                            MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                    )

                    Text(
                        text = published,
                        style =
                            MaterialTheme.typography.bodySmall,
                    )
                }

                if (ownedByMe) {
                    Box {
                        IconButton(
                            onClick = {
                                menuExpanded = true
                            },
                        ) {
                            Icon(
                                imageVector = Icons.Default.MoreVert,
                                contentDescription = stringResource(
                                    R.string.post_menu,
                                ),
                            )
                        }

                        DropdownMenu(
                            expanded = menuExpanded,
                            onDismissRequest = {
                                menuExpanded = false
                            },
                        ) {
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        text = stringResource(
                                            R.string.edit,
                                        ),
                                    )
                                },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Default.Edit,
                                        contentDescription = null,
                                    )
                                },
                                onClick = {
                                    menuExpanded = false
                                    onEditClick()
                                },
                            )

                            DropdownMenuItem(
                                text = {
                                    Text(
                                        text = stringResource(
                                            R.string.delete_post,
                                        ),
                                    )
                                },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Default.Delete,
                                        contentDescription = null,
                                    )
                                },
                                onClick = {
                                    menuExpanded = false
                                    onDeleteClick()
                                },
                            )
                        }
                    }
                }
            }

            Text(
                text = content,
                modifier = Modifier.padding(top = 16.dp),
                style = MaterialTheme.typography.bodyMedium,
            )
            if (!link.isNullOrBlank()) {
                ExternalLinkText(
                    link = link,
                )
            }

            attachment?.let { media ->
                MediaAttachment(
                    attachment = media,
                    modifier = Modifier.padding(
                        top = 16.dp,
                    ),
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start,
            ) {
                IconButton(
                    onClick = onLikeClick,
                ) {
                    Icon(
                        imageVector = if (likedByMe) {
                            Icons.Default.Favorite
                        } else {
                            Icons.Outlined.FavoriteBorder
                        },
                        contentDescription =
                            stringResource(R.string.like),
                        tint =
                            MaterialTheme.colorScheme.primary,
                    )
                }

                Text(
                    text = formatCount(likes),
                    color = MaterialTheme.colorScheme.primary,
                )

                Spacer(modifier = Modifier.size(8.dp))

                IconButton(
                    onClick = onShareClick,
                ) {
                    Icon(
                        imageVector = Icons.Default.Share,
                        contentDescription =
                            stringResource(R.string.share),
                        tint =
                            MaterialTheme.colorScheme.primary,
                    )
                }
            }
        }
    }
}

private fun formatCount(count: Int): String {
    return when {
        count >= 1_000_000 -> {
            val millions = count / 1_000_000
            val decimal =
                (count % 1_000_000) / 100_000

            if (decimal == 0) {
                "${millions}М"
            } else {
                "$millions,${decimal}М"
            }
        }

        count >= 1_000 -> {
            val thousands = count / 1_000
            val decimal = (count % 1_000) / 100

            if (decimal == 0) {
                "${thousands}К"
            } else {
                "$thousands,${decimal}К"
            }
        }

        else -> count.toString()
    }
}

@Preview(
    name = "Собственная публикация",
    showBackground = true,
    backgroundColor = 0xFFFEF7FF,
)
@Composable
private fun PostCardPreview() {
    NeWorkTheme {
        PostCard(
            author = "Leo Lipshutz",
            published = "21.02.2022 14:23",
            content = "Шляпа — это головной убор, который " +
                    "носили в Древней Греции. В наше время " +
                    "шляпы носят для защиты от солнца.",
            link = "https://netology.ru",
            attachment = null,
            likedByMe = true,
            likes = 1500,
            ownedByMe = true,
            onLikeClick = {},
            onShareClick = {},
            onDeleteClick = {},
            onEditClick = {},
            modifier = Modifier.padding(8.dp),
        )
    }
}