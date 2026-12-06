plugins {
    alias(libs.plugins.kotlin.jvm)
}

group = "org.tywrapstudios"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation(libs.kotlinpoet)
    implementation(libs.ktor.client.core)
    implementation(rootProject)

    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(21)
}

tasks.test {
    useJUnitPlatform()
}