package ru.netology.nework.ui.events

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
import ru.netology.nework.domain.model.Event
import ru.netology.nework.domain.model.EventType
import ru.netology.nework.ui.theme.NeWorkTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EventDetailsScreen(
    state: EventDetailsUiState,
    onBackClick: () -> Unit,
    onLikeClick: () -> Unit,
    onShareClick: () -> Unit,
    onParticipantsClick: () -> Unit,
    onLinkClick: (String) -> Unit,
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
                            R.string.event_details,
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
        EventDetailsContent(
            state = state,
            onLikeClick = onLikeClick,
            onShareClick = onShareClick,
            onParticipantsClick =
                onParticipantsClick,
            onLinkClick = onLinkClick,
            onRetryClick = onRetryClick,
            modifier = Modifier.padding(innerPadding),
        )
    }
}

@Composable
private fun EventDetailsContent(
    state: EventDetailsUiState,
    onLikeClick: () -> Unit,
    onShareClick: () -> Unit,
    onParticipantsClick: () -> Unit,
    onLinkClick: (String) -> Unit,
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val event = state.event
    val errorMessageRes = state.errorMessageRes

    Box(
        modifier = modifier.fillMaxSize(),
    ) {
        when {
            state.isLoading && event == null -> {
                CircularProgressIndicator(
                    modifier = Modifier.align(
                        Alignment.Center,
                    ),
                )
            }

            errorMessageRes != null &&
                    event == null -> {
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

            event == null -> {
                Text(
                    text = stringResource(
                        R.string.event_not_found,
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
                        participatedByMe =
                            event.participatedByMe,

                        // Управление событием уже доступно
                        // в меню на экране списка.
                        ownedByMe = false,

                        onLikeClick = onLikeClick,
                        onShareClick = onShareClick,
                        onParticipantsClick =
                            onParticipantsClick,
                        onEditClick = {},
                        onDeleteClick = {},
                        onLinkClick = onLinkClick,
                    )
                }
            }
        }
    }
}

@Preview(
    name = "Подробности события",
    showBackground = true,
    backgroundColor = 0xFFFEF7FF,
)
@Composable
private fun EventDetailsScreenPreview() {
    NeWorkTheme {
        EventDetailsScreen(
            state = EventDetailsUiState(
                event = Event(
                    id = 1,
                    author = "Lydia Westervelt",
                    published = "11.05.2022 11:21",
                    type = EventType.OFFLINE,
                    eventDate = "16.05.2022 12:00",
                    content =
                        "Приглашаю провести уютный вечер " +
                                "за увлекательными играми!",
                    link = "https://example.com",
                    likedByMe = true,
                    likes = 2,
                    participants = 2,
                    participatedByMe = true,
                    ownedByMe = true,
                ),
            ),
            onBackClick = {},
            onLikeClick = {},
            onShareClick = {},
            onParticipantsClick = {},
            onLinkClick = {},
            onRetryClick = {},
        )
    }
}