package ru.netology.nework.ui.users

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.netology.nework.R
import ru.netology.nework.domain.model.Job
import ru.netology.nework.domain.model.User
import ru.netology.nework.ui.components.UserAvatar
import ru.netology.nework.ui.jobs.JobCard
import ru.netology.nework.ui.theme.NeWorkTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserDetailsScreen(
    state: UserDetailsUiState,
    onBackClick: () -> Unit,
    onRetryClick: () -> Unit,
    onJobsRetryClick: () -> Unit,
    onJobLinkClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(
                            R.string.user_profile,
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
        UserDetailsContent(
            state = state,
            onRetryClick = onRetryClick,
            onJobsRetryClick = onJobsRetryClick,
            onJobLinkClick = onJobLinkClick,
            modifier = Modifier.padding(innerPadding),
        )
    }
}

@Composable
private fun UserDetailsContent(
    state: UserDetailsUiState,
    onRetryClick: () -> Unit,
    onJobsRetryClick: () -> Unit,
    onJobLinkClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val user = state.user
    val errorMessageRes = state.errorMessageRes

    Box(
        modifier = modifier.fillMaxSize(),
    ) {
        when {
            state.isLoading && user == null -> {
                CircularProgressIndicator(
                    modifier = Modifier.align(
                        Alignment.Center,
                    ),
                )
            }

            errorMessageRes != null &&
                    user == null -> {
                ErrorContent(
                    messageRes = errorMessageRes,
                    onRetryClick = onRetryClick,
                    modifier = Modifier.align(
                        Alignment.Center,
                    ),
                )
            }

            user == null -> {
                Text(
                    text = stringResource(
                        R.string.user_not_found,
                    ),
                    modifier = Modifier.align(
                        Alignment.Center,
                    ),
                )
            }

            else -> {
                UserProfileContent(
                    user = user,
                    state = state,
                    onJobsRetryClick =
                        onJobsRetryClick,
                    onJobLinkClick =
                        onJobLinkClick,
                )
            }
        }
    }
}

@Composable
private fun UserProfileContent(
    user: User,
    state: UserDetailsUiState,
    onJobsRetryClick: () -> Unit,
    onJobLinkClick: (String) -> Unit,
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(24.dp),
        horizontalAlignment =
            Alignment.CenterHorizontally,
        verticalArrangement =
            Arrangement.spacedBy(12.dp),
    ) {
        item {
            UserAvatar(
                name = user.name,
                avatarUrl = user.avatar,
                modifier = Modifier.size(112.dp),
            )
        }

        item {
            Text(
                text = user.name,
                style =
                    MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
            )
        }

        item {
            Text(
                text = "@${user.login}",
                style = MaterialTheme.typography.bodyLarge,
                color =
                    MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }

        item {
            Text(
                text = stringResource(R.string.jobs),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 20.dp),
                style =
                    MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )
        }

        when {
            state.isJobsLoading &&
                    state.jobs.isEmpty() -> {
                item {
                    CircularProgressIndicator(
                        modifier = Modifier.padding(24.dp),
                    )
                }
            }

            state.jobsErrorMessageRes != null &&
                    state.jobs.isEmpty() -> {
                item {
                    ErrorContent(
                        messageRes =
                            state.jobsErrorMessageRes,
                        onRetryClick =
                            onJobsRetryClick,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }

            state.jobs.isEmpty() -> {
                item {
                    Text(
                        text = stringResource(
                            R.string.jobs_empty,
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 16.dp),
                    )
                }
            }

            else -> {
                items(
                    items = state.jobs,
                    key = { job -> job.id },
                ) { job ->
                    JobCard(
                        job = job,
                        onLinkClick =
                            onJobLinkClick,
                    )
                }
            }
        }
    }
}

@Composable
private fun ErrorContent(
    messageRes: Int,
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    androidx.compose.foundation.layout.Column(
        modifier = modifier.padding(24.dp),
        horizontalAlignment =
            Alignment.CenterHorizontally,
        verticalArrangement =
            Arrangement.spacedBy(16.dp),
    ) {
        Text(
            text = stringResource(messageRes),
        )

        Button(
            onClick = onRetryClick,
        ) {
            Text(
                text = stringResource(R.string.retry),
            )
        }
    }
}

@Preview(
    name = "Профиль с работами",
    showBackground = true,
    backgroundColor = 0xFFFEF7FF,
)
@Composable
private fun UserDetailsScreenPreview() {
    NeWorkTheme {
        UserDetailsScreen(
            state = UserDetailsUiState(
                user = User(
                    id = 1,
                    name = "Adison Levin",
                    login = "jgummerao",
                ),
                jobs = listOf(
                    Job(
                        id = 1,
                        name = "Netology",
                        position = "Android Developer",
                        start = "15.01.2024",
                        finish = null,
                        link = "https://netology.ru",
                    ),
                    Job(
                        id = 2,
                        name = "Example Company",
                        position = "Junior Developer",
                        start = "01.02.2022",
                        finish = "20.12.2023",
                    ),
                ),
            ),
            onBackClick = {},
            onRetryClick = {},
            onJobsRetryClick = {},
            onJobLinkClick = {},
        )
    }
}