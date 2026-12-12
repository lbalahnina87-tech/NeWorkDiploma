package ru.netology.nework.data.mapper

import ru.netology.nework.data.dto.AttachmentDto
import ru.netology.nework.data.dto.AttachmentTypeDto
import ru.netology.nework.domain.model.Attachment
import ru.netology.nework.domain.model.AttachmentType

fun AttachmentDto.toDomain(): Attachment {
    return Attachment(
        url = url,
        type = when (type) {
            AttachmentTypeDto.IMAGE ->
                AttachmentType.IMAGE

            AttachmentTypeDto.VIDEO ->
                AttachmentType.VIDEO

            AttachmentTypeDto.AUDIO ->
                AttachmentType.AUDIO
        },
    )
}