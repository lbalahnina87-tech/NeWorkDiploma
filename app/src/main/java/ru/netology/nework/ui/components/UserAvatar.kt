package ru.netology.nework.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.size
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import ru.netology.nework.R
import ru.netology.nework.ui.theme.NeWorkTheme

@Composable
fun UserAvatar(
    name: String,
    avatarUrl: String?,
    modifier: Modifier = Modifier,
) {
    var imageLoadFailed by remember(avatarUrl) {
        mutableStateOf(false)
    }

    Box(
        modifier = modifier
            .clip(CircleShape)
            .background(
                MaterialTheme.colorScheme.primary,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = name
                .firstOrNull()
                ?.uppercase()
                ?: "?",
            color = MaterialTheme.colorScheme.onPrimary,
            style = MaterialTheme.typography.titleMedium,
        )

        if (
            !avatarUrl.isNullOrBlank() &&
            !imageLoadFailed
        ) {
            AsyncImage(
                model = ImageRequest.Builder(
                    LocalContext.current,
                )
                    .data(avatarUrl)
                    .crossfade(true)
                    .build(),
                contentDescription = stringResource(
                    R.string.user_avatar,
                    name,
                ),
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
                onError = {
                    imageLoadFailed = true
                },
            )
        }
    }
}

@Preview(
    name = "Аватар без фотографии",
    showBackground = true,
    backgroundColor = 0xFFFEF7FF,
)
@Composable
private fun UserAvatarPreview() {
    NeWorkTheme {
        UserAvatar(
            name = "Adison Levin",
            avatarUrl = null,
            modifier = Modifier.size(80.dp),
        )
    }
}