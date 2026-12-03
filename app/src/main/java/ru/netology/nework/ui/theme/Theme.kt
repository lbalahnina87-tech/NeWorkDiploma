package ru.netology.nework.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val NeWorkColorScheme = lightColorScheme(
    primary = NeWorkPrimary,
    onPrimary = NeWorkOnPrimary,

    primaryContainer = NeWorkInputBackground,
    onPrimaryContainer = NeWorkTextPrimary,

    secondary = NeWorkPrimary,
    onSecondary = NeWorkOnPrimary,

    secondaryContainer = NeWorkInputBackground,
    onSecondaryContainer = NeWorkTextPrimary,

    background = NeWorkBackground,
    onBackground = NeWorkOnBackground,

    surface = NeWorkCardBackground,
    onSurface = NeWorkTextPrimary,

    surfaceVariant = NeWorkInputBackground,
    onSurfaceVariant = NeWorkTextPrimary,

    outline = NeWorkOutline,
    outlineVariant = NeWorkOutline
)

@Composable
fun NeWorkTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = NeWorkColorScheme,
        typography = Typography,
        content = content
    )
}