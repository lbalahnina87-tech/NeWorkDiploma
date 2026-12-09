package ru.netology.nework.ui.users

import androidx.compose.foundation.BorderStroke


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.netology.nework.ui.theme.NeWorkTheme
import ru.netology.nework.ui.components.UserAvatar

@Composable
fun UserCard(
    name: String,
    login: String,
    avatarUrl: String?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    OutlinedCard(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.outline,
        ),
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            UserAvatar(
                name = name,
                avatarUrl = avatarUrl,
                modifier = Modifier.size(44.dp),
            )

            Column(
                modifier = Modifier.padding(start = 12.dp),
            ) {
                Text(
                    text = name,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                )

                Text(
                    text = login,
                    style = MaterialTheme.typography.bodySmall,
                )
            }
        }
    }
}

@Preview(
    name = "Карточка пользователя",
    showBackground = true,
    backgroundColor = 0xFFFEF7FF,
)
@Composable
private fun UserCardPreview() {
    NeWorkTheme {
        UserCard(
            name = "Adison Levin",
            login = "jgummerao",
            avatarUrl = null,
            onClick = {},
            modifier = Modifier.padding(8.dp),
        )
    }
}