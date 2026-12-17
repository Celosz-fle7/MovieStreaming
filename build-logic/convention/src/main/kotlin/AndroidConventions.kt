import com.android.build.api.dsl.ApplicationExtension
import org.gradle.api.JavaVersion
import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

private const val COMPOSE_COMPILER = "1.5.14"
private const val COMPOSE_BOM = "androidx.compose:compose-bom:2024.06.00"

private fun Project.configureKotlin() {
    pluginManager.apply("org.jetbrains.kotlin.android")
    tasks.withType(KotlinCompile::class.java).configureEach {
        kotlinOptions {
            jvmTarget = "17"
        }
    }
}

private fun Project.addComposeDependencies() {
    dependencies {
        add("implementation", "androidx.core:core-ktx:1.13.1")
        add("implementation", "org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")
        add("implementation", platform(COMPOSE_BOM))
        add("implementation", "androidx.compose.ui:ui")
        add("implementation", "androidx.compose.foundation:foundation")
        add("implementation", "androidx.compose.material3:material3")
        add("implementation", "androidx.compose.ui:ui-tooling-preview")
        add("implementation", "androidx.lifecycle:lifecycle-runtime-compose:2.8.2")
        add("implementation", "androidx.lifecycle:lifecycle-viewmodel-compose:2.8.2")
        add("debugImplementation", "androidx.compose.ui:ui-tooling")
    }
}

class AndroidApplicationConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("com.android.application")
        configureKotlin()
        extensions.configure<ApplicationExtension> {
            compileSdk = 34
            defaultConfig {
                minSdk = 24
                targetSdk = 34
                versionCode = 1
                versionName = "1.0.0"
            }
            buildFeatures {
                compose = true
            }
            composeOptions {
                kotlinCompilerExtensionVersion = COMPOSE_COMPILER
            }
            compileOptions {
                sourceCompatibility = JavaVersion.VERSION_17
                targetCompatibility = JavaVersion.VERSION_17
            }
            packaging {
                resources {
                    excludes += "/META-INF/{AL2.0,LGPL2.1}"
                }
            }
        }
        addComposeDependencies()
    }
}

class AndroidLibraryConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("com.android.library")
        configureKotlin()
        extensions.configure<LibraryExtension> {
            compileSdk = 34
            defaultConfig {
                minSdk = 24
            }
            buildFeatures {
                compose = true
                buildConfig = false
            }
            composeOptions {
                kotlinCompilerExtensionVersion = COMPOSE_COMPILER
            }
            compileOptions {
                sourceCompatibility = JavaVersion.VERSION_17
                targetCompatibility = JavaVersion.VERSION_17
            }
        }
        addComposeDependencies()
    }
}

class AndroidFeatureConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("streaming.android.library")
        dependencies {
            add("implementation", project(":core:common"))
            add("implementation", project(":core:mvi"))
            add("implementation", project(":core:designsystem"))
        }
    }
}
