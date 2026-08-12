package com.clsoft.workflowstemplate.domain

interface PostsRepository {
    suspend fun getPosts(): List<Post>
}

