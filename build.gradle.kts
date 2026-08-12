plugins {
    id("com.android.application") version "8.7.3" apply false
    id("org.jetbrains.kotlin.android") version "2.0.21" apply false
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.21" apply false
    id("org.jetbrains.kotlin.plugin.serialization") version "2.0.21" apply false
    id("io.gitlab.arturbosch.detekt") version "1.23.8" apply false
    id("org.cyclonedx.bom") version "3.3.0"
}

tasks.register("jacocoTestReport") {
    group = "verification"
    description = "Generates the JaCoCo report used by CI."
    dependsOn(":app:jacocoTestReport")
}
