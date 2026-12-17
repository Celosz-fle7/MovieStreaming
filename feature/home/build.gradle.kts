plugins {
    id("streaming.android.feature")
}

android {
    namespace = "com.streaming.feature.home"
}

dependencies {
    implementation(project(":core:network"))
    implementation(project(":core:api-contract"))

    implementation("androidx.compose.material:material-icons-extended")
    implementation("io.coil-kt:coil-compose:2.6.0")
    testImplementation("junit:junit:4.13.2")
}
