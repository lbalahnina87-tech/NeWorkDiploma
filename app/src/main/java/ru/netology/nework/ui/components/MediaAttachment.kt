package ru.netology.nework.ui.components

import android.content.ActivityNotFoundException
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Audiotrack
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import ru.netology.nework.R
import ru.netology.nework.domain.model.Attachment
import ru.netology.nework.domain.model.AttachmentType

@Composable
fun MediaAttachment(
    attachment: Attachment,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current

    val openErrorText = stringResource(
        R.string.media_open_error,
    )

    fun openMedia(mimeType: String) {
        try {
            val intent = Intent(
                Intent.ACTION_VIEW,
            ).apply {
                setDataAndType(
                    attachment.url.toUri(),
                    mimeType,
                )
            }

            context.startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(
                context,
                openErrorText,
                Toast.LENGTH_LONG,
            ).show()
        }
    }

    when (attachment.type) {
        AttachmentType.IMAGE -> {
            AsyncImage(
                model = ImageRequest.Builder(context)
                    .data(attachment.url)
                    .crossfade(true)
                    .build(),
                contentDescription = stringResource(
                    R.string.attachment_image,
                ),
                modifier = modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .clip(
                        RoundedCornerShape(12.dp),
                    ),
                contentScale = ContentScale.Crop,
            )
        }

        AttachmentType.VIDEO -> {
            OutlinedButton(
                onClick = {
                    openMedia("video/*")
                },
                modifier = modifier.fillMaxWidth(),
            ) {
                Icon(
                    imageVector =
                        Icons.Default.PlayArrow,
                    contentDescription = null,
                )

                Spacer(
                    modifier = Modifier.size(8.dp),
                )

                Text(
                    text = stringResource(
                        R.string.open_video,
                    ),
                )
            }
        }

        AttachmentType.AUDIO -> {
            OutlinedButton(
                onClick = {
                    openMedia("audio/*")
                },
                modifier = modifier.fillMaxWidth(),
            ) {
                Icon(
                    imageVector =
                        Icons.Default.Audiotrack,
                    contentDescription = null,
                )

                Spacer(
                    modifier = Modifier.size(8.dp),
                )

                Text(
                    text = stringResource(
                        R.string.open_audio,
                    ),
                )
            }
        }
    }
}