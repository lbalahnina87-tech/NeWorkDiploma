package ru.netology.nework.ui.events

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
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
import ru.netology.nework.domain.model.EventType

@Composable
fun EventListRoute(
    onEventClick: (Long) -> Unit = {},
    onAddClick: () -> Unit = {},
    onEditClick: (Long) -> Unit = {},
    viewModel: EventViewModel = hiltViewModel(),
) {
    val state by
    viewModel.state.collectAsStateWithLifecycle()

    val context = LocalContext.current

    val shareChooserTitle =
        stringResource(R.string.share_event)

    val onlineText =
        stringResource(R.string.event_online)

    val offlineText =
        stringResource(R.string.event_offline)

    val linkOpenErrorText =
        stringResource(R.string.event_link_open_error)

    var eventIdPendingDelete by rememberSaveable {
        mutableStateOf<Long?>(null)
    }

    LaunchedEffect(Unit) {
        viewModel.loadEvents()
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

    EventListScreen(
        state = state,
        onEventClick = onEventClick,
        onLikeClick = viewModel::toggleLike,
        onShareClick = { eventId ->
            state.events
                .firstOrNull { event ->
                    event.id == eventId
                }
                ?.let { event ->
                    val typeText = when (event.type) {
                        EventType.ONLINE -> onlineText
                        EventType.OFFLINE -> offlineText
                    }

                    val shareText = buildString {
                        append(event.author)
                        append("\n")
                        append(typeText)
                        append(" — ")
                        append(event.eventDate)
                        append("\n\n")
                        append(event.content)

                        if (!event.link.isNullOrBlank()) {
                            append("\n\n")
                            append(event.link)
                        }
                    }

                    val sendIntent =
                        Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"

                            putExtra(
                                Intent.EXTRA_TEXT,
                                shareText,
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
        onParticipantsClick =
            viewModel::toggleParticipation,
        onEditClick = onEditClick,
        onDeleteClick = { eventId ->
            eventIdPendingDelete = eventId
        },
        onLinkClick = { link ->
            try {
                context.startActivity(
                    Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse(link),
                    ),
                )
            } catch (_: ActivityNotFoundException) {
                Toast.makeText(
                    context,
                    linkOpenErrorText,
                    Toast.LENGTH_LONG,
                ).show()
            }
        },
        onAddClick = onAddClick,
        onRetryClick = viewModel::loadEvents,
    )

    if (eventIdPendingDelete != null) {
        DeleteEventDialog(
            onConfirm = {
                val eventId = eventIdPendingDelete

                eventIdPendingDelete = null

                if (eventId != null) {
                    viewModel.deleteEvent(eventId)
                }
            },
            onDismiss = {
                eventIdPendingDelete = null
            },
        )
    }
}

@Composable
private fun DeleteEventDialog(
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = {
            Icon(
                imageVector = Icons.Default.Delete,
                contentDescription = null,
            )
        },
        title = {
            Text(
                text = stringResource(
                    R.string.delete_event_title,
                ),
            )
        },
        text = {
            Text(
                text = stringResource(
                    R.string.delete_event_message,
                ),
            )
        },
        confirmButton = {
            TextButton(
                onClick = onConfirm,
            ) {
                Text(
                    text = stringResource(
                        R.string.delete_event,
                    ),
                )
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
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