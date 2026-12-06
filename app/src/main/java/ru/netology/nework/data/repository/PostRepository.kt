package ru.netology.nework.data.repository

import javax.inject.Inject
import javax.inject.Singleton
import ru.netology.nework.data.mapper.toDomain
import ru.netology.nework.data.remote.PostApi
import ru.netology.nework.domain.model.Post

@Singleton
class PostRepository @Inject constructor(
    private val postApi: PostApi,
) {

    suspend fun getPosts(): List<Post> {
        return postApi.getPosts().map { postDto ->
            postDto.toDomain()
        }
    }

    suspend fun likePost(postId: Long): Post {
        return postApi
            .likePost(postId)
            .toDomain()
    }

    suspend fun unlikePost(postId: Long): Post {
        return postApi
            .unlikePost(postId)
            .toDomain()
    }
}