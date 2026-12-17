plugins {
    id("streaming.android.library")
}

android {
    namespace = "com.streaming.core.downloads"
}

dependencies {

    implementation(project(":core:common"))

    testImplementation("junit:junit:4.13.2")
}
