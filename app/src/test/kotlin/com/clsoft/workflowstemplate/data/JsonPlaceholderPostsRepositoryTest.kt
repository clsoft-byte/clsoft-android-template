package com.clsoft.workflowstemplate.data

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class JsonPlaceholderPostsRepositoryTest {
    @Test
    fun getPostsMapsAndSortsApiPosts() = runTest {
        val repository = JsonPlaceholderPostsRepository(
            api = FakePostsApi(
                posts = listOf(
                    PostDto(userId = 2, id = 2, title = " second ", body = " body 2 "),
                    PostDto(userId = 1, id = 1, title = " first ", body = " body 1 "),
                ),
            ),
        )

        val posts = repository.getPosts()

        assertEquals(listOf(1, 2), posts.map { it.id })
        assertEquals("first", posts.first().title)
        assertEquals("body 1", posts.first().body)
    }

    private class FakePostsApi(
        private val posts: List<PostDto>,
    ) : PostsApi {
        override suspend fun fetchPosts(): List<PostDto> = posts
    }
}

