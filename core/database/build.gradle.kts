plugins {
    id("streaming.android.library")
    id("com.google.devtools.ksp")
}

android {
    namespace = "com.streaming.core.database"
}

dependencies {

    implementation(project(":core:common"))
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")
    implementation("androidx.datastore:datastore-preferences:1.1.1")
    ksp("androidx.room:room-compiler:2.6.1")

    testImplementation("junit:junit:4.13.2")
}
