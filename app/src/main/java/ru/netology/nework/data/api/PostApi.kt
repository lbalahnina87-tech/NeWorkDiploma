package ru.netology.nework.data.remote

import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import ru.netology.nework.data.dto.PostDto

interface PostApi {

    @GET("api/posts")
    suspend fun getPosts(): List<PostDto>

    @POST("api/posts/{postId}/likes")
    suspend fun likePost(
        @Path("postId") postId: Long,
    ): PostDto

    @DELETE("api/posts/{postId}/likes")
    suspend fun unlikePost(
        @Path("postId") postId: Long,
    ): PostDto
}