package com.clsoft.workflowstemplate.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.clsoft.workflowstemplate.domain.PostsRepository

class PostsViewModelFactory(
    private val repository: PostsRepository,
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        require(modelClass.isAssignableFrom(PostsViewModel::class.java)) {
            "Unknown ViewModel class: ${modelClass.name}"
        }
        return PostsViewModel(repository) as T
    }
}

