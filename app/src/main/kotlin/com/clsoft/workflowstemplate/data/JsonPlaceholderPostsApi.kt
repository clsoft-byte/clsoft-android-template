package com.clsoft.workflowstemplate.data

import java.net.HttpURLConnection
import java.net.URL
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json

class JsonPlaceholderPostsApi(
    private val baseUrl: String,
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO,
    private val json: Json = Json { ignoreUnknownKeys = true },
) : PostsApi {
    override suspend fun fetchPosts(): List<PostDto> = withContext(ioDispatcher) {
        json.decodeFromString<List<PostDto>>(
            readTextFrom("$baseUrl/posts"),
        )
    }

    private fun readTextFrom(url: String): String {
        val connection = URL(url).openConnection() as HttpURLConnection
        connection.requestMethod = "GET"
        connection.connectTimeout = TIMEOUT_MILLIS
        connection.readTimeout = TIMEOUT_MILLIS

        return try {
            val responseCode = connection.responseCode
            if (responseCode !in httpSuccessRange) {
                error("Request failed with HTTP $responseCode.")
            }
            connection.inputStream.bufferedReader().use { it.readText() }
        } finally {
            connection.disconnect()
        }
    }

    private companion object {
        const val TIMEOUT_MILLIS = 10_000
        val httpSuccessRange = 200..299
    }
}
