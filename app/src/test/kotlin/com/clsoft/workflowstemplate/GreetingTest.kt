package com.clsoft.workflowstemplate

import org.junit.Assert.assertEquals
import org.junit.Test

class GreetingTest {
    @Test
    fun greetingReturnsTemplateName() {
        assertEquals("Android workflows template", greeting())
    }
}

