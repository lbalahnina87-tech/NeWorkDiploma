package ru.netology.nework.ui.events

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun EventListRoute(
    onEventClick: (Long) -> Unit = {},
    onAddClick: () -> Unit = {},
    onShareClick: (Long) -> Unit = {},
    onParticipantsClick: (Long) -> Unit = {},
    onMenuClick: (Long) -> Unit = {},
    onLinkClick: (String) -> Unit = {},
    viewModel: EventViewModel = viewModel(),
) {
    val state = viewModel.state.collectAsState().value

    EventListScreen(
        state = state,
        onEventClick = onEventClick,
        onLikeClick = viewModel::toggleLike,
        onShareClick = onShareClick,
        onParticipantsClick = onParticipantsClick,
        onMenuClick = onMenuClick,
        onLinkClick = onLinkClick,
        onAddClick = onAddClick,
    )
}