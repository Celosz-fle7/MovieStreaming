plugins {
    id("streaming.android.feature")
}

android {
    namespace = "com.streaming.feature.player"
}

dependencies {
    implementation(project(":core:network"))
    implementation("androidx.media3:media3-exoplayer:1.3.1")
    implementation("androidx.media3:media3-exoplayer-hls:1.3.1")
    implementation("androidx.media3:media3-ui:1.3.1")
    implementation(project(":core:media"))

    implementation("androidx.activity:activity-compose:1.9.0")
    implementation("androidx.compose.material:material-icons-extended")
    testImplementation("junit:junit:4.13.2")
}
