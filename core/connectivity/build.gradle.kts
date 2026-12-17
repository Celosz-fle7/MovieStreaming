plugins {
    id("streaming.android.library")
}

android {
    namespace = "com.streaming.core.connectivity"
}

dependencies {

    implementation("androidx.core:core-ktx:1.13.1")

    testImplementation("junit:junit:4.13.2")
}
