package ru.netology.nework.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import ru.netology.nework.R
import ru.netology.nework.ui.theme.NeWorkTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NeWorkTopAppBar(
    isAuthenticated: Boolean,
    onProfileClick: () -> Unit,
    onSignOutClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    TopAppBar(
        modifier = modifier,
        title = {
            Text(
                text = stringResource(
                    R.string.app_name,
                ),
            )
        },
        actions = {
            IconButton(
                onClick = onProfileClick,
            ) {
                Icon(
                    imageVector =
                        Icons.Default.AccountCircle,
                    contentDescription =
                        stringResource(
                            if (isAuthenticated) {
                                R.string.open_profile
                            } else {
                                R.string.sign_in
                            },
                        ),
                )
            }

            if (isAuthenticated) {
                IconButton(
                    onClick = onSignOutClick,
                ) {
                    Icon(
                        imageVector =
                            Icons.Default.Logout,
                        contentDescription =
                            stringResource(
                                R.string.sign_out,
                            ),
                    )
                }
            }
        },
    )
}

@Preview(showBackground = true)
@Composable
private fun NeWorkTopAppBarGuestPreview() {
    NeWorkTheme {
        NeWorkTopAppBar(
            isAuthenticated = false,
            onProfileClick = {},
            onSignOutClick = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun NeWorkTopAppBarAuthenticatedPreview() {
    NeWorkTheme {
        NeWorkTopAppBar(
            isAuthenticated = true,
            onProfileClick = {},
            onSignOutClick = {},
        )
    }
}