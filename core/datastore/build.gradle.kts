plugins {
    id("streaming.android.library")
}

android {
    namespace = "com.streaming.core.datastore"
}

dependencies {

    implementation(project(":core:common"))
    implementation("androidx.datastore:datastore-preferences:1.1.1")

    testImplementation("junit:junit:4.13.2")
}
