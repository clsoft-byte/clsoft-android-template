package com.clsoft.workflowstemplate

data class AppEnvironment(
    val code: String,
    val displayName: String,
    val apiBaseUrl: String,
)

object AppEnvironmentRegistry {
    private val environments = mapOf(
        "dev" to AppEnvironment(
            code = "dev",
            displayName = "Development",
            apiBaseUrl = "https://api.dev.example.com",
        ),
        "qa" to AppEnvironment(
            code = "qa",
            displayName = "QA",
            apiBaseUrl = "https://api.qa.example.com",
        ),
        "prod" to AppEnvironment(
            code = "prod",
            displayName = "Production",
            apiBaseUrl = "https://api.example.com",
        ),
    )

    fun fromFlavor(flavor: String): AppEnvironment =
        environments[flavor.lowercase()] ?: error("Unsupported flavor: $flavor")

    fun supportedFlavors(): Set<String> = environments.keys
}

