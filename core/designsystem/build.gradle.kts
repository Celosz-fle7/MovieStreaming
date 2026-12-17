plugins {
    id("streaming.android.library")
}

android {
    namespace = "com.streaming.core.designsystem"
}

dependencies {
    api("io.coil-kt:coil-compose:2.6.0")
    implementation("androidx.compose.material:material-icons-extended")
    testImplementation("junit:junit:4.13.2")
}
