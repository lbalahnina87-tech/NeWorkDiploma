package ru.netology.nework.ui.users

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

@Composable
fun UserDetailsRoute(
    userId: Long,
    onBackClick: () -> Unit,
    viewModel: UserDetailsViewModel =
        hiltViewModel(),
) {
    val state by
    viewModel.state.collectAsStateWithLifecycle()

    val context = LocalContext.current

    val linkOpenErrorText =
        stringResource(R.string.job_link_open_error)

    LaunchedEffect(userId) {
        viewModel.loadUser(userId)
        viewModel.loadJobs(userId)
    }

    UserDetailsScreen(
        state = state,
        onBackClick = onBackClick,
        onRetryClick = {
            viewModel.loadUser(userId)
        },
        onJobsRetryClick = {
            viewModel.loadJobs(userId)
        },
        onJobLinkClick = { link ->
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
    )
}