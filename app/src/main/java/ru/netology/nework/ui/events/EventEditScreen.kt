package ru.netology.nework.ui.events

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.netology.nework.R
import ru.netology.nework.domain.model.EventType
import ru.netology.nework.ui.components.SaveIconButton
import ru.netology.nework.ui.theme.NeWorkTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EventEditScreen(
    state: EventEditUiState,
    onContentChange: (String) -> Unit,
    onTypeChange: (EventType) -> Unit,
    onDateChange: (String) -> Unit,
    onTimeChange: (String) -> Unit,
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
                            if (state.isEditing) {
                                R.string.edit_event
                            } else {
                                R.string.new_event
                            },
                        ),
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBackClick,
                        enabled = !state.isSaving,
                    ) {
                        Icon(
                            imageVector =
                                Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription =
                                stringResource(R.string.back),
                        )
                    }
                },
                actions = {
                    when {
                        state.isSaving -> {
                            CircularProgressIndicator(
                                modifier = Modifier
                                    .padding(end = 16.dp)
                                    .size(24.dp),
                                strokeWidth = 2.dp,
                            )
                        }

                        !state.isLoading -> {
                            SaveIconButton(
                                onClick = onSaveClick,
                            )
                        }
                    }
                },
            )
        },
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            if (state.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.align(
                        Alignment.Center,
                    ),
                )
            } else {
                EventEditForm(
                    state = state,
                    onContentChange = onContentChange,
                    onTypeChange = onTypeChange,
                    onDateChange = onDateChange,
                    onTimeChange = onTimeChange,
                    onLinkChange = onLinkChange,
                )
            }
        }
    }
}

@Composable
private fun EventEditForm(
    state: EventEditUiState,
    onContentChange: (String) -> Unit,
    onTypeChange: (EventType) -> Unit,
    onDateChange: (String) -> Unit,
    onTimeChange: (String) -> Unit,
    onLinkChange: (String) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        OutlinedTextField(
            value = state.content,
            onValueChange = onContentChange,
            modifier = Modifier.fillMaxWidth(),
            enabled = !state.isSaving,
            label = {
                Text(
                    text = stringResource(
                        R.string.event_content,
                    ),
                )
            },
            placeholder = {
                Text(
                    text = stringResource(
                        R.string.event_content_hint,
                    ),
                )
            },
            isError = state.showContentError,
            supportingText = {
                if (state.showContentError) {
                    Text(
                        text = stringResource(
                            R.string.event_content_required,
                        ),
                        color = MaterialTheme.colorScheme.error,
                    )
                }
            },
            keyboardOptions = KeyboardOptions(
                capitalization =
                    KeyboardCapitalization.Sentences,
                imeAction = ImeAction.Default,
            ),
            minLines = 5,
        )

        Text(
            text = stringResource(R.string.event_format),
            style = MaterialTheme.typography.titleMedium,
        )

        Row(
            horizontalArrangement =
                Arrangement.spacedBy(12.dp),
        ) {
            FilterChip(
                selected = state.type == EventType.ONLINE,
                onClick = {
                    onTypeChange(EventType.ONLINE)
                },
                label = {
                    Text(
                        text = stringResource(
                            R.string.event_online,
                        ),
                    )
                },
                enabled = !state.isSaving,
            )

            FilterChip(
                selected = state.type == EventType.OFFLINE,
                onClick = {
                    onTypeChange(EventType.OFFLINE)
                },
                label = {
                    Text(
                        text = stringResource(
                            R.string.event_offline,
                        ),
                    )
                },
                enabled = !state.isSaving,
            )
        }

        OutlinedTextField(
            value = state.date,
            onValueChange = onDateChange,
            modifier = Modifier.fillMaxWidth(),
            enabled = !state.isSaving,
            label = {
                Text(
                    text = stringResource(
                        R.string.event_date,
                    ),
                )
            },
            placeholder = {
                Text(
                    text = stringResource(
                        R.string.event_date_hint,
                    ),
                )
            },
            isError = state.showDateError,
            supportingText = {
                if (state.showDateError) {
                    Text(
                        text = stringResource(
                            R.string.event_date_error,
                        ),
                        color = MaterialTheme.colorScheme.error,
                    )
                }
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Next,
            ),
        )

        OutlinedTextField(
            value = state.time,
            onValueChange = onTimeChange,
            modifier = Modifier.fillMaxWidth(),
            enabled = !state.isSaving,
            label = {
                Text(
                    text = stringResource(
                        R.string.event_time,
                    ),
                )
            },
            placeholder = {
                Text(
                    text = stringResource(
                        R.string.event_time_hint,
                    ),
                )
            },
            isError = state.showTimeError,
            supportingText = {
                if (state.showTimeError) {
                    Text(
                        text = stringResource(
                            R.string.event_time_error,
                        ),
                        color = MaterialTheme.colorScheme.error,
                    )
                }
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Next,
            ),
        )

        OutlinedTextField(
            value = state.link,
            onValueChange = onLinkChange,
            modifier = Modifier.fillMaxWidth(),
            enabled = !state.isSaving,
            label = {
                Text(
                    text = stringResource(
                        R.string.event_link,
                    ),
                )
            },
            placeholder = {
                Text(
                    text = stringResource(
                        R.string.event_link_hint,
                    ),
                )
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Uri,
                imeAction = ImeAction.Done,
            ),
        )
    }
}

@Preview(
    name = "Новое событие",
    showBackground = true,
    backgroundColor = 0xFFFEF7FF,
)
@Composable
private fun NewEventScreenPreview() {
    NeWorkTheme {
        EventEditScreen(
            state = EventEditUiState(
                date = "15.12.2026",
                time = "19:00",
            ),
            onContentChange = {},
            onTypeChange = {},
            onDateChange = {},
            onTimeChange = {},
            onLinkChange = {},
            onBackClick = {},
            onSaveClick = {},
        )
    }
}

@Preview(
    name = "Редактирование события",
    showBackground = true,
    backgroundColor = 0xFFFEF7FF,
)
@Composable
private fun EditEventScreenPreview() {
    NeWorkTheme {
        EventEditScreen(
            state = EventEditUiState(
                eventId = 10,
                content =
                    "Приглашаем на встречу сообщества.",
                type = EventType.OFFLINE,
                date = "20.12.2026",
                time = "18:30",
                link = "https://example.com",
            ),
            onContentChange = {},
            onTypeChange = {},
            onDateChange = {},
            onTimeChange = {},
            onLinkChange = {},
            onBackClick = {},
            onSaveClick = {},
        )
    }
}