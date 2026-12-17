plugins {
    id("streaming.android.feature")
}

android {
    namespace = "com.streaming.feature.auth"
}

dependencies {
    implementation(project(":core:security"))

    implementation("androidx.compose.material:material-icons-extended")
    testImplementation("junit:junit:4.13.2")
}
