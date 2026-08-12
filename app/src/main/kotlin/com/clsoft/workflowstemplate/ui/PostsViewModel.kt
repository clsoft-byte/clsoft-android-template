package com.clsoft.workflowstemplate.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.clsoft.workflowstemplate.domain.Post
import com.clsoft.workflowstemplate.domain.PostsRepository
import kotlinx.coroutines.launch

class PostsViewModel(
    private val repository: PostsRepository,
) : ViewModel() {
    var uiState: PostsUiState by mutableStateOf(PostsUiState.Loading)
        private set

    init {
        loadPosts()
    }

    fun loadPosts() {
        uiState = PostsUiState.Loading
        viewModelScope.launch {
            uiState = runCatching { repository.getPosts() }
                .fold(
                    onSuccess = { posts -> PostsUiState.Content(posts = posts) },
                    onFailure = { error ->
                        PostsUiState.Error(
                            message = error.message ?: "Unable to load posts.",
                        )
                    },
                )
        }
    }

    fun selectPost(post: Post) {
        val content = uiState as? PostsUiState.Content ?: return
        uiState = content.copy(selectedPost = post)
    }

    fun clearSelection() {
        val content = uiState as? PostsUiState.Content ?: return
        uiState = content.copy(selectedPost = null)
    }
}
