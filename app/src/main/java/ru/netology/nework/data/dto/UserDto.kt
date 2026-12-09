package ru.netology.nework.data.dto

data class UserDto(
    val id: Long,
    val login: String,
    val name: String,
    val avatar: String? = null,
)