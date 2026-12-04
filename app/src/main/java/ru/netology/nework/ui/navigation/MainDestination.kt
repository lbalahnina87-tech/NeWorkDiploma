package ru.netology.nework.ui.navigation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.RssFeed
import androidx.compose.ui.graphics.vector.ImageVector
import ru.netology.nework.R

sealed class MainDestination(
    val route: String,
    @StringRes val labelRes: Int,
    val icon: ImageVector,
) {
    data object Posts : MainDestination(
        route = "posts",
        labelRes = R.string.posts,
        icon = Icons.Default.RssFeed,
    )

    data object Events : MainDestination(
        route = "events",
        labelRes = R.string.events,
        icon = Icons.Default.Event,
    )

    data object Users : MainDestination(
        route = "users",
        labelRes = R.string.users,
        icon = Icons.Default.People,
    )
}