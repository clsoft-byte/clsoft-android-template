package com.clsoft.workflowstemplate.data

import com.clsoft.workflowstemplate.domain.Post
import com.clsoft.workflowstemplate.domain.PostsRepository

class JsonPlaceholderPostsRepository(
    private val api: PostsApi,
) : PostsRepository {
    override suspend fun getPosts(): List<Post> =
        api.fetchPosts()
            .map { dto -> dto.toDomain() }
            .sortedBy { post -> post.id }

    private fun PostDto.toDomain(): Post =
        Post(
            id = id,
            userId = userId,
            title = title.trim(),
            body = body.trim(),
        )
}

