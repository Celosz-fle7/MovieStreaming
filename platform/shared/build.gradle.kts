plugins {
    id("streaming.android.library")
}

android {
    namespace = "com.streaming.platform.shared"
}

dependencies {
    implementation(project(":core:network"))
    implementation(project(":core:designsystem"))
}
