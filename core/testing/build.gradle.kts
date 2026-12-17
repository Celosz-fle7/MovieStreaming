plugins {
    id("streaming.android.library")
}

android {
    namespace = "com.streaming.core.testing"
}

dependencies {
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.8.1")

    testImplementation("junit:junit:4.13.2")
}
