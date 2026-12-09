package ru.netology.nework.data.mapper

import ru.netology.nework.data.dto.UserDto
import ru.netology.nework.domain.model.User

fun UserDto.toDomain(): User {
    return User(
        id = id,
        name = name,
        login = login,
        avatar = avatar,
    )
}