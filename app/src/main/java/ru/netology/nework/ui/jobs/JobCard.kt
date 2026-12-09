package ru.netology.nework.ui.jobs

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.netology.nework.R
import ru.netology.nework.domain.model.Job
import ru.netology.nework.ui.theme.NeWorkTheme

@Composable
fun JobCard(
    job: Job,
    onLinkClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    OutlinedCard(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.outline,
        ),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
        ) {
            Text(
                text = job.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
            )

            Text(
                text = job.position,
                modifier = Modifier.padding(top = 4.dp),
                style = MaterialTheme.typography.bodyLarge,
            )

            val finishText = job.finish
                ?: stringResource(R.string.works_now)

            Text(
                text = stringResource(
                    R.string.job_period,
                    job.start,
                    finishText,
                ),
                modifier = Modifier.padding(top = 8.dp),
                style = MaterialTheme.typography.bodyMedium,
                color =
                    MaterialTheme.colorScheme.onSurfaceVariant,
            )

            if (!job.link.isNullOrBlank()) {
                Text(
                    text = job.link,
                    modifier = Modifier
                        .padding(top = 12.dp)
                        .clickable {
                            onLinkClick(job.link)
                        },
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.bodyMedium,
                    textDecoration = TextDecoration.Underline,
                )
            }
        }
    }
}

@Preview(
    name = "Текущее место работы",
    showBackground = true,
    backgroundColor = 0xFFFEF7FF,
)
@Composable
private fun CurrentJobCardPreview() {
    NeWorkTheme {
        JobCard(
            job = Job(
                id = 1,
                name = "Netology",
                position = "Android Developer",
                start = "15.01.2024",
                finish = null,
                link = "https://netology.ru",
            ),
            onLinkClick = {},
            modifier = Modifier.padding(8.dp),
        )
    }
}