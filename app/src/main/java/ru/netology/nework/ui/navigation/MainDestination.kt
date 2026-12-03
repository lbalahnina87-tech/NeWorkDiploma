package ru.netology.nework.ui.navigation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.RssFeed
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.People
import androidx.compose.ui.graphics.vector.ImageVector
import ru.netology.nework.R

sealed class MainDestination(
    val route: String,
    @StringRes val titleRes: Int,
    val icon: ImageVector
) {

    object Posts : MainDestination(
        route = "posts",
        titleRes = R.string.posts,
        icon = Icons.Default.RssFeed
    )

    object Events : MainDestination(
        route = "events",
        titleRes = R.string.events,
        icon = Icons.Default.Event
    )

    object Users : MainDestination(
        route = "users",
        titleRes = R.string.users,
        icon = Icons.Default.People
    )

    companion object {
        val bottomBarItems = listOf(
            Posts,
            Events,
            Users
        )
    }
}