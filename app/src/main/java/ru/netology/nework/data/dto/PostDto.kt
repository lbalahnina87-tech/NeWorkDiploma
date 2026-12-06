package ru.netology.nework.data.dto

data class PostDto(
    val id: Long,
    val authorId: Long,
    val author: String,
    val authorAvatar: String? = null,
    val authorJob: String? = null,
    val content: String,
    val published: String,
    val coords: CoordinatesDto? = null,
    val link: String? = null,
    val likeOwnerIds: List<Long> = emptyList(),
    val mentionIds: List<Long> = emptyList(),
    val mentionedMe: Boolean = false,
    val likedByMe: Boolean = false,
    val attachment: AttachmentDto? = null,
    val ownedByMe: Boolean = false,
    val users: Map<Long, UserPreviewDto> = emptyMap(),
)

data class CoordinatesDto(
    val lat: Double,
    val long: Double,
)

data class AttachmentDto(
    val url: String,
    val type: AttachmentTypeDto,
)

enum class AttachmentTypeDto {
    IMAGE,
    VIDEO,
    AUDIO,
}

data class UserPreviewDto(
    val name: String,
    val avatar: String? = null,
)