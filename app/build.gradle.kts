plugins {
    id("streaming.android.application")
}

android {
    namespace = "com.streaming.app"
    defaultConfig {
        applicationId = "com.streaming.vod"
        versionCode = 1
        versionName = "1.0.0"
    }
}

dependencies {
    implementation(project(":platform:phone"))
    implementation(project(":platform:tv"))
    implementation(project(":platform:shared"))
    implementation(project(":core:designsystem"))
    implementation(project(":core:navigation"))
    implementation(project(":core:network"))
    implementation(project(":core:database"))
    implementation(project(":core:datastore"))
    implementation(project(":core:media"))
    implementation(project(":core:image"))
    implementation(project(":core:security"))
    implementation(project(":core:downloads"))
    implementation(project(":core:background"))
    implementation(project(":core:permissions"))
    implementation(project(":core:connectivity"))
    implementation(project(":core:analytics"))
    implementation(project(":core:logging"))
    implementation(project(":core:localization"))
    implementation(project(":core:api-contract"))
    implementation(project(":native:android"))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.media3.exoplayer)
    implementation(libs.media3.ui)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.test.junit)
    androidTestImplementation(libs.androidx.test.espresso)
}
