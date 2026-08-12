package com.clsoft.workflowstemplate

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AppEnvironmentRegistryTest {
    @Test
    fun supportedFlavorsContainsExpectedEnvironments() {
        assertEquals(setOf("dev", "qa", "prod"), AppEnvironmentRegistry.supportedFlavors())
    }

    @Test
    fun fromFlavorReturnsQaConfiguration() {
        val environment = AppEnvironmentRegistry.fromFlavor("qa")

        assertEquals("qa", environment.code)
        assertEquals("QA", environment.displayName)
        assertTrue(environment.apiBaseUrl.contains("qa"))
    }

    @Test(expected = IllegalStateException::class)
    fun fromFlavorRejectsUnknownFlavor() {
        AppEnvironmentRegistry.fromFlavor("demo")
    }
}

