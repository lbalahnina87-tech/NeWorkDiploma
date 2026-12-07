package ru.netology.nework.domain.model

data class Post(
    val id: Long,
    val author: String,
    val published: String,
    val content: String,
    val likedByMe: Boolean = false,
    val likes: Int = 0,
    val ownedByMe: Boolean = false,
)