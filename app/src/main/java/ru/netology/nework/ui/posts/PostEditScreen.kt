package ru.netology.nework.ui.posts

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.netology.nework.R
import ru.netology.nework.ui.components.SaveIconButton
import ru.netology.nework.ui.theme.NeWorkTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostEditScreen(
    state: PostEditUiState,
    onContentChange: (String) -> Unit,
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
                                R.string.edit_post
                            } else {
                                R.string.new_post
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
                OutlinedTextField(
                    value = state.content,
                    onValueChange = onContentChange,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    enabled = !state.isSaving,
                    placeholder = {
                        Text(
                            text = stringResource(
                                R.string.post_content_hint,
                            ),
                        )
                    },
                    isError = state.showContentError,
                    supportingText = {
                        if (state.showContentError) {
                            Text(
                                text = stringResource(
                                    R.string.post_content_required,
                                ),
                                color =
                                    MaterialTheme.colorScheme.error,
                            )
                        }
                    },
                    keyboardOptions = KeyboardOptions(
                        capitalization =
                            KeyboardCapitalization.Sentences,
                        imeAction = ImeAction.Default,
                    ),
                    singleLine = false,
                )
            }
        }
    }
}

@Preview(
    name = "Новая публикация",
    showBackground = true,
    backgroundColor = 0xFFFEF7FF,
)
@Composable
private fun NewPostScreenPreview() {
    NeWorkTheme {
        PostEditScreen(
            state = PostEditUiState(),
            onContentChange = {},
            onBackClick = {},
            onSaveClick = {},
        )
    }
}

@Preview(
    name = "Редактирование публикации",
    showBackground = true,
    backgroundColor = 0xFFFEF7FF,
)
@Composable
private fun EditPostScreenPreview() {
    NeWorkTheme {
        PostEditScreen(
            state = PostEditUiState(
                postId = 10,
                content = "Текст существующей публикации",
            ),
            onContentChange = {},
            onBackClick = {},
            onSaveClick = {},
        )
    }
}