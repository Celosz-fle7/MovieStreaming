plugins {
    id("streaming.android.feature")
}

android {
    namespace = "com.streaming.feature.detail"
}

dependencies {
    implementation(project(":core:network"))

    implementation("androidx.activity:activity-compose:1.9.0")
    implementation("androidx.compose.material:material-icons-extended")
    testImplementation("junit:junit:4.13.2")
}
