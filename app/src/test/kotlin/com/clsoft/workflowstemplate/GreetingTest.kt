package com.clsoft.workflowstemplate

import org.junit.Assert.assertEquals
import org.junit.Test

class GreetingTest {
    @Test
    fun greetingReturnsTemplateNameWithEnvironment() {
        assertEquals("Android workflows template - QA", greeting("QA"))
    }
}
