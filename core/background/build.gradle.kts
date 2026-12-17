plugins {
    id("streaming.android.library")
}

android {
    namespace = "com.streaming.core.background"
}

dependencies {

    implementation("androidx.work:work-runtime-ktx:2.9.0")
    implementation("androidx.core:core-ktx:1.13.1")

    testImplementation("junit:junit:4.13.2")
}
