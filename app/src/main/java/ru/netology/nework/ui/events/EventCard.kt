package ru.netology.nework.ui.events

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.People
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.netology.nework.R
import ru.netology.nework.domain.model.EventType
import ru.netology.nework.ui.theme.NeWorkTheme
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import ru.netology.nework.domain.model.Attachment
import ru.netology.nework.ui.components.MediaAttachment

@Composable
fun EventCard(
    author: String,
    published: String,
    type: EventType,
    eventDate: String,
    content: String,
    link: String?,
    attachment: Attachment?,
    likedByMe: Boolean,
    likes: Int,
    participants: Int,
    participatedByMe: Boolean,
    ownedByMe: Boolean,
    onLikeClick: () -> Unit,
    onShareClick: () -> Unit,
    onParticipantsClick: () -> Unit,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
    onLinkClick: (String) -> Unit,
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
                        .background(MaterialTheme.colorScheme.primary),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = author.firstOrNull()?.uppercase() ?: "?",
                        color = MaterialTheme.colorScheme.onPrimary,
                    )
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 12.dp),
                ) {
                    Text(
                        text = author,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                    )

                    Text(
                        text = published,
                        style = MaterialTheme.typography.bodySmall,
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
                                    R.string.event_menu,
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
                                            R.string.delete_event,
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
                text = when (type) {
                    EventType.ONLINE -> stringResource(R.string.event_online)
                    EventType.OFFLINE -> stringResource(R.string.event_offline)
                },
                modifier = Modifier.padding(top = 16.dp),
                style = MaterialTheme.typography.titleMedium,
            )

            Text(
                text = eventDate,
                style = MaterialTheme.typography.bodySmall,
            )

            Text(
                text = content,
                modifier = Modifier.padding(top = 24.dp),
                style = MaterialTheme.typography.bodyMedium,
            )

            if (!link.isNullOrBlank()) {
                Text(
                    text = link,
                    modifier = Modifier
                        .padding(top = 24.dp)
                        .clickable {
                            onLinkClick(link)
                        },
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.bodyMedium,
                    textDecoration = TextDecoration.Underline,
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
                    .padding(top = 24.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start,
            ) {
                IconButton(onClick = onLikeClick) {
                    Icon(
                        imageVector = if (likedByMe) {
                            Icons.Default.Favorite
                        } else {
                            Icons.Outlined.FavoriteBorder
                        },
                        contentDescription = stringResource(R.string.like),
                        tint = MaterialTheme.colorScheme.primary,
                    )
                }

                Text(
                    text = likes.toString(),
                    color = MaterialTheme.colorScheme.primary,
                )

                IconButton(onClick = onShareClick) {
                    Icon(
                        imageVector = Icons.Default.Share,
                        contentDescription = stringResource(R.string.share),
                        tint = MaterialTheme.colorScheme.primary,
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                IconButton(onClick = onParticipantsClick) {
                    Icon(
                        imageVector = Icons.Outlined.People,
                        contentDescription = stringResource(
                            R.string.event_participants,
                        ),
                        tint = if (participatedByMe) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        },
                    )
                }

                Text(
                    text = participants.toString(),
                    color = if (participatedByMe) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    },
                )
            }
        }
    }
}

@Preview(
    name = "Карточка события",
    showBackground = true,
    backgroundColor = 0xFFFEF7FF,
)
@Composable
private fun EventCardPreview() {
    NeWorkTheme {
        EventCard(
            author = "Lydia Westervelt",
            published = "11.05.22 11:21",
            type = EventType.OFFLINE,
            eventDate = "16.05.22 12:00",
            content = "Приглашаю провести уютный вечер за увлекательными играми! " +
                    "У нас есть несколько вариантов настолок, подходящих для любой компании.",
            link = "https://m2.material.io/components/cards",
            attachment = null,
            likedByMe = true,
            likes = 2,
            participants = 2,
            participatedByMe = true,
            onLikeClick = {},
            onShareClick = {},
            onParticipantsClick = {},
            ownedByMe = true,
            onEditClick = {},
            onDeleteClick = {},
            onLinkClick = {},
            modifier = Modifier.padding(8.dp),
        )
    }
}
