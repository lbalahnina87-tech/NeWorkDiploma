package ru.netology.nework.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import ru.netology.nework.R
import ru.netology.nework.ui.theme.NeWorkTheme

@Composable
fun SaveIconButton(
    onClick: () -> Unit,
    enabled: Boolean = true,
) {
    IconButton(
        onClick = onClick,
        enabled = enabled,
    ) {
        Icon(
            imageVector = Icons.Default.Check,
            contentDescription = stringResource(R.string.save),
            tint = if (enabled) {
                MaterialTheme.colorScheme.primary
            } else {
                MaterialTheme.colorScheme.onSurface.copy(
                    alpha = 0.38f,
                )
            },
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SaveIconButtonPreview() {
    NeWorkTheme {
        Surface {
            SaveIconButton(
                onClick = {},
            )
        }
    }
}