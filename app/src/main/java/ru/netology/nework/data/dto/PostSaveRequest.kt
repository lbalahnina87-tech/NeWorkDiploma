package ru.netology.nework.data.dto

data class PostSaveRequest(
    val id: Long = 0,
    val content: String,
)