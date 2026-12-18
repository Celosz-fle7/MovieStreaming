plugins {
    id("streaming.android.feature")
}

android {
    namespace = "com.streaming.feature.discover"
}

dependencies {
    implementation(project(":core:network"))

    implementation("androidx.compose.material:material-icons-extended")
    testImplementation("junit:junit:4.13.2")
}
