plugins {
    id("streaming.android.library")
}

android {
    namespace = "com.streaming.core.media"
}

dependencies {

    implementation(project(":core:common"))
    implementation("androidx.media3:media3-exoplayer:1.3.1")
    implementation("androidx.media3:media3-ui:1.3.1")
    implementation("androidx.media3:media3-session:1.3.1")

    testImplementation("junit:junit:4.13.2")
}
