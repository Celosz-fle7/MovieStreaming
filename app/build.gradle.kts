import java.io.File

plugins {
    id("streaming.android.application")
}

val stableKeystoreFile = System.getenv("KEYSTORE_FILE")?.let { File(it) } ?: File(rootDir, "app/streaming-release.jks")
val hasStableKeystore = stableKeystoreFile.exists()

android {
    namespace = "com.streaming.app"
    defaultConfig {
        applicationId = "com.streaming.vod"
        versionCode = 6
        versionName = "1.5.0"
    }
    signingConfigs {
        create("stable") {
            if (hasStableKeystore) {
                storeFile = stableKeystoreFile
                storePassword = System.getenv("KEYSTORE_PASSWORD") ?: ""
                keyAlias = System.getenv("KEY_ALIAS") ?: "streaming"
                keyPassword = System.getenv("KEY_PASSWORD") ?: ""
            }
        }
    }
    buildTypes {
        getByName("debug") {
            if (hasStableKeystore) signingConfig = signingConfigs.getByName("stable")
        }
        getByName("release") {
            if (hasStableKeystore) signingConfig = signingConfigs.getByName("stable")
        }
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
