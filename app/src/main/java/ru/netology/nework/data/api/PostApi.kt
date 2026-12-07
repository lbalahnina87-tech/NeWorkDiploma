package ru.netology.nework.data.remote

import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import ru.netology.nework.data.dto.PostDto
import ru.netology.nework.data.dto.PostSaveRequest

interface PostApi {

    @GET("api/posts")
    suspend fun getPosts(): List<PostDto>

    @GET("api/posts/{postId}")
    suspend fun getPostById(
        @Path("postId") postId: Long,
    ): PostDto

    @POST("api/posts")
    suspend fun savePost(
        @Body request: PostSaveRequest,
    ): PostDto

    @POST("api/posts/{postId}/likes")
    suspend fun likePost(
        @Path("postId") postId: Long,
    ): PostDto

    @DELETE("api/posts/{postId}/likes")
    suspend fun unlikePost(
        @Path("postId") postId: Long,
    ): PostDto

    @DELETE("api/posts/{postId}")
    suspend fun deletePost(
        @Path("postId") postId: Long,
    )
}