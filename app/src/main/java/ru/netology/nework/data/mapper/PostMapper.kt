package ru.netology.nework.data.mapper

import ru.netology.nework.data.dto.PostDto
import ru.netology.nework.domain.model.Post

fun PostDto.toDomain(): Post {
    return Post(
        id = id,
        author = author,
        published = published.toDisplayDate(),
        content = content,
        link = link,
        attachment = attachment?.toDomain(),
        likedByMe = likedByMe,
        likes = likeOwnerIds.size,
        ownedByMe = ownedByMe,
    )
}

private fun String.toDisplayDate(): String {
    val isIsoDate =
        length >= 16 &&
                getOrNull(4) == '-' &&
                getOrNull(7) == '-' &&
                getOrNull(10) == 'T'

    return if (isIsoDate) {
        val year = substring(0, 4)
        val month = substring(5, 7)
        val day = substring(8, 10)
        val time = substring(11, 16)

        "$day.$month.$year $time"
    } else {
        this
    }
}