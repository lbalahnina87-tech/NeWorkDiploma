package ru.netology.nework.domain.model

data class User(
    val id: Long,
    val name: String,
    val login: String,
    val avatar: String? = null,
)