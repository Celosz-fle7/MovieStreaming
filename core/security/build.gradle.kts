plugins {
    id("streaming.android.library")
}

android {
    namespace = "com.streaming.core.security"
}

dependencies {

    implementation("androidx.security:security-crypto:1.1.0-alpha06")

    testImplementation("junit:junit:4.13.2")
}
