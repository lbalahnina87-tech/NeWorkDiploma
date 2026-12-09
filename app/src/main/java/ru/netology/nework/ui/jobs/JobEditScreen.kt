package ru.netology.nework.ui.jobs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.netology.nework.R
import ru.netology.nework.ui.theme.NeWorkTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JobEditScreen(
    state: JobEditUiState,
    onNameChange: (String) -> Unit,
    onPositionChange: (String) -> Unit,
    onStartChange: (String) -> Unit,
    onFinishChange: (String) -> Unit,
    onLinkChange: (String) -> Unit,
    onBackClick: () -> Unit,
    onSaveClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(
                            if (state.isEditMode) {
                                R.string.job_edit_title
                            } else {
                                R.string.job_new_title
                            },
                        ),
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector =
                                Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null,
                        )
                    }
                },
                actions = {
                    TextButton(
                        onClick = onSaveClick,
                        enabled =
                            !state.isLoading &&
                                    !state.isSaving,
                    ) {
                        Text(stringResource(R.string.job_save))
                    }
                },
            )
        },
    ) { innerPadding ->
        if (state.isLoading) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                CircularProgressIndicator()
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .imePadding()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                if (state.isSaving) {
                    LinearProgressIndicator(
                        modifier = Modifier.fillMaxWidth(),
                    )
                }

                JobTextField(
                    value = state.name,
                    onValueChange = onNameChange,
                    label = stringResource(R.string.job_company),
                    hasError = state.nameHasError,
                    errorText = stringResource(
                        R.string.job_required_field,
                    ),
                )

                JobTextField(
                    value = state.position,
                    onValueChange = onPositionChange,
                    label = stringResource(R.string.job_position),
                    hasError = state.positionHasError,
                    errorText = stringResource(
                        R.string.job_required_field,
                    ),
                )

                JobTextField(
                    value = state.start,
                    onValueChange = onStartChange,
                    label = stringResource(
                        R.string.job_start_date,
                    ),
                    placeholder = stringResource(
                        R.string.job_date_hint,
                    ),
                    hasError = state.startHasError,
                    errorText = stringResource(
                        R.string.job_invalid_date,
                    ),
                )

                JobTextField(
                    value = state.finish,
                    onValueChange = onFinishChange,
                    label = stringResource(
                        R.string.job_finish_date,
                    ),
                    placeholder = stringResource(
                        R.string.job_date_hint,
                    ),
                    hasError = state.finishHasError,
                    errorText = stringResource(
                        R.string.job_invalid_date,
                    ),
                )

                JobTextField(
                    value = state.link,
                    onValueChange = onLinkChange,
                    label = stringResource(R.string.job_link),
                    hasError = state.linkHasError,
                    errorText = stringResource(
                        R.string.job_invalid_link,
                    ),
                    keyboardType = KeyboardType.Uri,
                )
            }
        }
    }
}

@Composable
private fun JobTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    hasError: Boolean,
    errorText: String,
    modifier: Modifier = Modifier,
    placeholder: String? = null,
    keyboardType: KeyboardType = KeyboardType.Text,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = {
            Text(label)
        },
        placeholder = placeholder?.let { text ->
            {
                Text(text)
            }
        },
        supportingText = if (hasError) {
            {
                Text(errorText)
            }
        } else {
            null
        },
        isError = hasError,
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            keyboardType = keyboardType,
        ),
        modifier = modifier.fillMaxWidth(),
    )
}

@Preview(
    name = "Новое место работы",
    showBackground = true,
)
@Composable
private fun NewJobPreview() {
    NeWorkTheme {
        JobEditScreen(
            state = JobEditUiState(),
            onNameChange = {},
            onPositionChange = {},
            onStartChange = {},
            onFinishChange = {},
            onLinkChange = {},
            onBackClick = {},
            onSaveClick = {},
        )
    }
}

@Preview(
    name = "Редактирование работы",
    showBackground = true,
)
@Composable
private fun EditJobPreview() {
    NeWorkTheme {
        JobEditScreen(
            state = JobEditUiState(
                id = 10,
                name = "Netology",
                position = "Android Developer",
                start = "15.01.2024",
                finish = "",
                link = "https://netology.ru",
            ),
            onNameChange = {},
            onPositionChange = {},
            onStartChange = {},
            onFinishChange = {},
            onLinkChange = {},
            onBackClick = {},
            onSaveClick = {},
        )
    }
}