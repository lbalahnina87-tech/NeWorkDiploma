package ru.netology.nework.data.mapper

import ru.netology.nework.data.dto.EventDto
import ru.netology.nework.domain.model.Event

fun EventDto.toDomain(): Event {
    return Event(
        id = id,
        author = author,
        published = published.toEventDisplayDate(),
        type = type,
        eventDate = datetime.toEventDisplayDate(),
        content = content,
        link = link,
        attachment = attachment?.toDomain(),
        likedByMe = likedByMe,
        likes = likeOwnerIds.size,
        participants = participantsIds.size,
        participatedByMe = participatedByMe,
        ownedByMe = ownedByMe,
    )
}

private fun String.toEventDisplayDate(): String {
    val isIsoDate =
        length >= 16 &&
                getOrNull(4) == '-' &&
                getOrNull(7) == '-' &&
                getOrNull(10) == 'T'

    if (!isIsoDate) {
        return this
    }

    val year = substring(0, 4)
    val month = substring(5, 7)
    val day = substring(8, 10)
    val time = substring(11, 16)

    return "$day.$month.$year $time"
}