package com.clsoft.workflowstemplate.ui

import com.clsoft.workflowstemplate.domain.Post
import com.clsoft.workflowstemplate.domain.PostsRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class PostsViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun initLoadsPosts() = runTest {
        val post = samplePost(id = 1)
        val viewModel = PostsViewModel(
            repository = FakePostsRepository(posts = listOf(post)),
        )

        advanceUntilIdle()

        val state = viewModel.uiState as PostsUiState.Content
        assertEquals(listOf(post), state.posts)
        assertNull(state.selectedPost)
    }

    @Test
    fun selectPostAndClearSelectionUpdateContentState() = runTest {
        val post = samplePost(id = 1)
        val viewModel = PostsViewModel(
            repository = FakePostsRepository(posts = listOf(post)),
        )
        advanceUntilIdle()

        viewModel.selectPost(post)
        assertEquals(post, (viewModel.uiState as PostsUiState.Content).selectedPost)

        viewModel.clearSelection()
        assertNull((viewModel.uiState as PostsUiState.Content).selectedPost)
    }

    @Test
    fun loadPostsReportsErrors() = runTest {
        val viewModel = PostsViewModel(
            repository = FakePostsRepository(error = IllegalStateException("Network failed")),
        )

        advanceUntilIdle()

        val state = viewModel.uiState
        assertTrue(state is PostsUiState.Error)
        assertEquals("Network failed", (state as PostsUiState.Error).message)
    }

    private fun samplePost(id: Int): Post =
        Post(
            id = id,
            userId = 7,
            title = "Title $id",
            body = "Body $id",
        )

    private class FakePostsRepository(
        private val posts: List<Post> = emptyList(),
        private val error: Throwable? = null,
    ) : PostsRepository {
        override suspend fun getPosts(): List<Post> {
            error?.let { throw it }
            return posts
        }
    }
}

