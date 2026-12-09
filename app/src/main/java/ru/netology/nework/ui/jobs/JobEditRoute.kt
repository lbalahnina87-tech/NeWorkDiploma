package ru.netology.nework.ui.jobs

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun JobEditRoute(
    jobId: Long,
    onBackClick: () -> Unit,
    onSaved: () -> Unit,
    viewModel: JobEditViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(jobId) {
        viewModel.loadJob(jobId)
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

    JobEditScreen(
        state = state,
        onNameChange = viewModel::onNameChange,
        onPositionChange = viewModel::onPositionChange,
        onStartChange = viewModel::onStartChange,
        onFinishChange = viewModel::onFinishChange,
        onLinkChange = viewModel::onLinkChange,
        onBackClick = onBackClick,
        onSaveClick = {
            viewModel.saveJob(onSuccess = onSaved)
        },
    )
}