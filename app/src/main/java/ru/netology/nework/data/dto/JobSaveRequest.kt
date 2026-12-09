package ru.netology.nework.data.dto

data class JobSaveRequest(
    val id: Long = 0,
    val name: String,
    val position: String,
    val start: String,
    val finish: String? = null,
    val link: String? = null,
)