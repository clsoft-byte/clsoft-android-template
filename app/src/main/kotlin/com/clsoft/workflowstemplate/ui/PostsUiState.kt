package com.clsoft.workflowstemplate.ui

import com.clsoft.workflowstemplate.domain.Post

sealed interface PostsUiState {
    data object Loading : PostsUiState
    data class Content(
        val posts: List<Post>,
        val selectedPost: Post? = null,
    ) : PostsUiState
    data class Error(val message: String) : PostsUiState
}

