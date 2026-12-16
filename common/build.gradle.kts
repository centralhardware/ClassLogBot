plugins {
    kotlin("jvm")
    kotlin("plugin.serialization")
}

val poiVersion: String by rootProject.extra
val luceneVersion: String by rootProject.extra
val ktorVersion: String by rootProject.extra

dependencies {
    // Database
    api("com.github.seratch:kotliquery:1.9.1")
    api("org.postgresql:postgresql:42.7.15")
    api("com.zaxxer:HikariCP:7.1.0")
    api("org.flywaydb:flyway-core:13.13.0")
    api("org.flywaydb:flyway-database-postgresql:13.13.0")

    // Serialization
    api("io.ktor:ktor-serialization-kotlinx-json:$ktorVersion")

    // Ktor Client for Firefly III
    api("io.ktor:ktor-client-core:$ktorVersion")
    api("io.ktor:ktor-client-cio:$ktorVersion")
    api("io.ktor:ktor-client-content-negotiation:$ktorVersion")
    api("io.ktor:ktor-client-logging:$ktorVersion")

    // Utilities
    api("io.arrow-kt:arrow-core:2.3.0.1")
    api("io.minio:minio:9.0.4")

    // Excel
    api("org.apache.poi:poi:$poiVersion")
    api("org.apache.poi:poi-ooxml:$poiVersion")

    // Search
    api("org.apache.lucene:lucene-core:$luceneVersion")
    api("org.apache.lucene:lucene-queryparser:$luceneVersion")
    api("org.apache.lucene:lucene-backward-codecs:$luceneVersion")
    api("org.apache.lucene:lucene-codecs:$luceneVersion")

    // Scheduling
    api("dev.inmo:krontab:3.2.0")

    // Telegram (brings tgbotapi + kslog transitively)
    api("com.github.centralhardware:ktgbotapi-commons:9f24505bc9")

    // Test dependencies
    testImplementation("org.junit.jupiter:junit-jupiter:6.1.3")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:6.1.3")
    testImplementation("org.testcontainers:postgresql:1.21.4")
    testImplementation("org.testcontainers:junit-jupiter:1.21.4")
}

tasks.withType<Test>().configureEach {
    useJUnitPlatform()
}
