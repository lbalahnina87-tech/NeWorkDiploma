package ru.netology.nework.ui.events

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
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
    onMenuClick: (Long) -> Unit = {},
    viewModel: EventViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    val shareChooserTitle = stringResource(R.string.share_event)
    val onlineText = stringResource(R.string.event_online)
    val offlineText = stringResource(R.string.event_offline)
    val linkOpenErrorText = stringResource(R.string.event_link_open_error)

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
                .firstOrNull { event -> event.id == eventId }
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

                    val sendIntent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_TEXT, shareText)
                    }

                    context.startActivity(
                        Intent.createChooser(
                            sendIntent,
                            shareChooserTitle,
                        ),
                    )
                }
        },
        onParticipantsClick = viewModel::toggleParticipation,
        onMenuClick = onMenuClick,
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
}
