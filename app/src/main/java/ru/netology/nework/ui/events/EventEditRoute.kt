package ru.netology.nework.ui.events

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun EventEditRoute(
    eventId: Long,
    onBackClick: () -> Unit,
    onEventSaved: () -> Unit,
    viewModel: EventEditViewModel = hiltViewModel(),
) {
    val state by
    viewModel.state.collectAsStateWithLifecycle()

    val context = LocalContext.current

    LaunchedEffect(eventId) {
        viewModel.loadEvent(eventId)
    }

    LaunchedEffect(state.errorMessageRes) {
        state.errorMessageRes?.let { messageRes ->
            Toast.makeText(
                context,
                messageRes,
                Toast.LENGTH_LONG,
            ).show()

            viewModel.consumeError()
        }
    }

    EventEditScreen(
        state = state,
        onContentChange =
            viewModel::onContentChange,
        onTypeChange =
            viewModel::onTypeChange,
        onDateChange =
            viewModel::onDateChange,
        onTimeChange =
            viewModel::onTimeChange,
        onLinkChange =
            viewModel::onLinkChange,
        onBackClick = onBackClick,
        onSaveClick = {
            viewModel.saveEvent(
                onSuccess = onEventSaved,
            )
        },
    )
}