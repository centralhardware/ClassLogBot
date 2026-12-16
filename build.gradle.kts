plugins {
    kotlin("jvm") version "2.5.0" apply false
    kotlin("plugin.serialization") version "2.5.0" apply false
    kotlin("multiplatform") version "2.5.0" apply false
    kotlin("plugin.compose") version "2.5.0" apply false
    id("org.jetbrains.compose") version "1.13.0" apply false
    id("com.google.cloud.tools.jib") version "3.5.5" apply false
}

group = "me.centralhardware.znatoki.telegram.statistic"
version = "1.0-SNAPSHOT"

allprojects {
    repositories {
        mavenCentral()
        exclusiveContent {
            forRepository { maven("https://nexus.inmo.dev/repository/maven-releases") }
            filter { includeGroup("dev.inmo") }
        }
        google()
        maven("https://jitpack.io")
    }
}

// Shared version variables
extra["poiVersion"] = "6.0.0"
extra["luceneVersion"] = "10.6.1"
extra["ktorVersion"] = "3.6.2"

// JVM modules; web-frontend is Kotlin Multiplatform (Wasm)
configure(listOf(project(":common"), project(":bot"), project(":web"))) {
    apply(plugin = "org.jetbrains.kotlin.jvm")

    tasks.withType<Test>().configureEach {
        useJUnitPlatform()
        // Show each test's outcome in CI logs, so a skipped Testcontainers test is visible.
        testLogging {
            events("passed", "skipped", "failed")
        }
    }
}
