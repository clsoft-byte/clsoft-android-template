package com.clsoft.workflowstemplate

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(
            TextView(this).apply {
                text = greeting(getString(R.string.environment_name))
                textSize = 20f
            }
        )
    }
}

fun greeting(environmentName: String): String = "Android workflows template - $environmentName"
