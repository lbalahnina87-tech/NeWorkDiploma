package ru.netology.nework.data.repository

import javax.inject.Inject
import javax.inject.Singleton
import ru.netology.nework.data.mapper.toDomain
import ru.netology.nework.data.remote.UserApi
import ru.netology.nework.domain.model.User

@Singleton
class UserRepository @Inject constructor(
    private val userApi: UserApi,
) {

    suspend fun getUsers(): List<User> {
        return userApi.getUsers().map { userDto ->
            userDto.toDomain()
        }
    }

    suspend fun getUserById(
        userId: Long,
    ): User {
        return userApi
            .getUserById(userId)
            .toDomain()
    }
}