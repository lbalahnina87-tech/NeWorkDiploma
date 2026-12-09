package ru.netology.nework.data.mapper

import ru.netology.nework.data.dto.JobDto
import ru.netology.nework.domain.model.Job

fun JobDto.toDomain(): Job {
    return Job(
        id = id,
        name = name,
        position = position,
        start = start.toJobDisplayDate(),
        finish = finish?.toJobDisplayDate(),
        link = link,
    )
}

private fun String.toJobDisplayDate(): String {
    val isIsoDate =
        length >= 10 &&
                getOrNull(4) == '-' &&
                getOrNull(7) == '-'

    if (!isIsoDate) {
        return this
    }

    val year = substring(0, 4)
    val month = substring(5, 7)
    val day = substring(8, 10)

    return "$day.$month.$year"
}