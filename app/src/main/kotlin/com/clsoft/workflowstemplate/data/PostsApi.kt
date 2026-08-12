package com.clsoft.workflowstemplate.data

interface PostsApi {
    suspend fun fetchPosts(): List<PostDto>
}

