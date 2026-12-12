package ru.netology.nework.ui.profile

import android.content.ActivityNotFoundException
import android.content.Intent
import android.widget.Toast
import androidx.compose.material3.AlertDialog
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
import androidx.core.net.toUri
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import ru.netology.nework.R


@Composable
fun ProfileRoute(
    userId: Long,
    refreshJobs: Boolean,
    onJobsRefreshed: () -> Unit,
    onBackClick: () -> Unit,
    onAddJobClick: () -> Unit,
    onEditJobClick: (Long) -> Unit,
    viewModel: ProfileViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current
    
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
    val linkOpenErrorText = stringResource(
        R.string.link_open_error,
    )

    var jobIdPendingDelete by rememberSaveable {
        mutableStateOf<Long?>(null)
    }

    LaunchedEffect(userId) {
        viewModel.loadProfile(userId)
    }
    LaunchedEffect(refreshJobs) {
        if (refreshJobs) {
            viewModel.refreshJobs()
            onJobsRefreshed()
        }
    }
    ProfileScreen(
        state = state,
        onBackClick = onBackClick,
        onUserRetryClick = {
            viewModel.retryUser(userId)
        },
        onJobsRetryClick = viewModel::retryJobs,
        onJobLinkClick = { link ->
            try {
                context.startActivity(
                    Intent(
                        Intent.ACTION_VIEW,
                        link.toUri(),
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
        onAddJobClick = onAddJobClick,
        onEditJobClick = onEditJobClick,
        onDeleteJobClick = { jobId ->
            jobIdPendingDelete = jobId
        },
    )

    if (jobIdPendingDelete != null) {
        AlertDialog(
            onDismissRequest = {
                jobIdPendingDelete = null
            },
            title = {
                Text(
                    text = stringResource(
                        R.string.job_delete_title,
                    ),
                )
            },
            text = {
                Text(
                    text = stringResource(
                        R.string.job_delete_message,
                    ),
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        val jobId = jobIdPendingDelete
                        jobIdPendingDelete = null

                        if (jobId != null) {
                            viewModel.deleteJob(jobId)
                        }
                    },
                ) {
                    Text(
                        text = stringResource(
                            R.string.job_delete,
                        ),
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        jobIdPendingDelete = null
                    },
                ) {
                    Text(
                        text = stringResource(
                            R.string.job_cancel,
                        ),
                    )
                }
            },
        )
    }
}