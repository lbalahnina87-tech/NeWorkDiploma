package ru.netology.nework.ui.components

import android.content.ActivityNotFoundException
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import ru.netology.nework.R

@Composable
fun ExternalLinkText(
    link: String,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current

    val errorText = stringResource(
        R.string.link_open_error,
    )

    Text(
        text = link,
        modifier = modifier
            .padding(top = 16.dp)
            .clickable {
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
                        errorText,
                        Toast.LENGTH_LONG,
                    ).show()
                }
            },
        color = MaterialTheme.colorScheme.primary,
        style = MaterialTheme.typography.bodyMedium,
        textDecoration = TextDecoration.Underline,
    )
}