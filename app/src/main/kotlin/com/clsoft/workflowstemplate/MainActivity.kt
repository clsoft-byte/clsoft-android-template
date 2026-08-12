package com.clsoft.workflowstemplate

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.clsoft.workflowstemplate.data.JsonPlaceholderPostsApi
import com.clsoft.workflowstemplate.data.JsonPlaceholderPostsRepository
import com.clsoft.workflowstemplate.ui.PostsApp
import com.clsoft.workflowstemplate.ui.theme.PostsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val baseUrl = getString(R.string.api_base_url)
            val repository = remember(baseUrl) {
                JsonPlaceholderPostsRepository(
                    api = JsonPlaceholderPostsApi(baseUrl = baseUrl),
                )
            }

            PostsTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    PostsApp(repository = repository)
                }
            }
        }
    }
}

