plugins {
    id("streaming.android.library")
}

android {
    namespace = "com.streaming.core.network"
}

dependencies {

    implementation(project(":core:common"))
    implementation(project(":core:api-contract"))
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")

    testImplementation("junit:junit:4.13.2")
}
