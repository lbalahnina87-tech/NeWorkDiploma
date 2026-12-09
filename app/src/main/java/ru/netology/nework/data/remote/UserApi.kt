package ru.netology.nework.data.remote

import retrofit2.http.GET
import retrofit2.http.Path
import ru.netology.nework.data.dto.UserDto

interface UserApi {

    @GET("api/users")
    suspend fun getUsers(): List<UserDto>

    @GET("api/users/{userId}")
    suspend fun getUserById(
        @Path("userId") userId: Long,
    ): UserDto
}