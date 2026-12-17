plugins {
    id("streaming.android.feature")
}

android {
    namespace = "com.streaming.feature.player"
}

dependencies {
    implementation(project(":core:media"))

    implementation("androidx.compose.material:material-icons-extended")
    testImplementation("junit:junit:4.13.2")
}
