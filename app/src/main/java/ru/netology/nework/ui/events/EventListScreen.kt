package ru.netology.nework.ui.events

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
import ru.netology.nework.domain.model.Event
import ru.netology.nework.domain.model.EventType
import ru.netology.nework.ui.theme.NeWorkTheme

@Composable
fun EventListScreen(
    state: EventListUiState = EventListUiState(),
    onEventClick: (Long) -> Unit = {},
    onLikeClick: (Long) -> Unit = {},
    onShareClick: (Long) -> Unit = {},
    onParticipantsClick: (Long) -> Unit = {},
    onEditClick: (Long) -> Unit = {},
    onDeleteClick: (Long) -> Unit = {},
    onLinkClick: (String) -> Unit = {},
    onAddClick: () -> Unit = {},
    onRetryClick: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val errorMessageRes = state.errorMessageRes

    Box(
        modifier = modifier.fillMaxSize(),
    ) {
        when {
            state.isLoading && state.events.isEmpty() -> {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center),
                )
            }

            errorMessageRes != null && state.events.isEmpty() -> {
                Column(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    Text(
                        text = stringResource(errorMessageRes),
                    )

                    Button(onClick = onRetryClick) {
                        Text(text = stringResource(R.string.retry))
                    }
                }
            }

            state.events.isEmpty() -> {
                Text(
                    text = stringResource(R.string.events_empty),
                    modifier = Modifier.align(Alignment.Center),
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
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    items(
                        items = state.events,
                        key = { event -> event.id },
                    ) { event ->
                        EventCard(
                            author = event.author,
                            published = event.published,
                            type = event.type,
                            eventDate = event.eventDate,
                            content = event.content,
                            link = event.link,
                            attachment = event.attachment,
                            likedByMe = event.likedByMe,
                            likes = event.likes,
                            participants = event.participants,
                            participatedByMe = event.participatedByMe,
                            ownedByMe = event.ownedByMe,
                            onLikeClick = {
                                onLikeClick(event.id)
                            },
                            onShareClick = {
                                onShareClick(event.id)
                            },
                            onParticipantsClick = {
                                onParticipantsClick(event.id)
                            },
                            onEditClick = {
                                onEditClick(event.id)
                            },
                            onDeleteClick = {
                                onDeleteClick(event.id)
                            },
                            onLinkClick = onLinkClick,
                            modifier = Modifier.clickable {
                                onEventClick(event.id)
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
                contentDescription = stringResource(R.string.add_event),
            )
        }
    }
}

private val previewEvents = listOf(
    Event(
        id = 1,
        author = "Lydia Westervelt",
        published = "11.05.22 11:21",
        type = EventType.OFFLINE,
        eventDate = "16.05.22 12:00",
        content = "Приглашаю провести уютный вечер за увлекательными играми! " +
                "У нас есть несколько вариантов настолок, подходящих для любой компании.",
        link = "https://m2.material.io/components/cards",
        likedByMe = true,
        likes = 2,
        participants = 2,
        participatedByMe = true,
    ),
    Event(
        id = 2,
        author = "Adison Levin",
        published = "21.08.22 14:23",
        type = EventType.ONLINE,
        eventDate = "28.08.22 19:00",
        content = "Приглашаем вас на увлекательную лекцию о том, " +
                "как правильно дрессировать котиков!",
        likedByMe = false,
        likes = 0,
        participants = 0,
        participatedByMe = false,
    ),
)

@Preview(
    name = "Список событий",
    showBackground = true,
    backgroundColor = 0xFFFEF7FF,
)
@Composable
private fun EventListScreenPreview() {
    NeWorkTheme {
        EventListScreen(
            state = EventListUiState(
                events = previewEvents,
            ),
        )
    }
}
