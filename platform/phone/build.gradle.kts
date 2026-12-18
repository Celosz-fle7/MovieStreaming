plugins {
    id("streaming.android.library")
}

android {
    namespace = "com.streaming.platform.phone"
}

dependencies {
    implementation(project(":platform:shared"))
    implementation(project(":feature:splash"))
    implementation(project(":feature:onboarding"))
    implementation(project(":feature:auth"))
    implementation(project(":feature:home"))
    implementation(project(":feature:discover"))
    implementation(project(":feature:search"))
    implementation(project(":feature:catalog"))
    implementation(project(":feature:detail"))
    implementation(project(":feature:player"))
    implementation(project(":feature:mylist"))
    implementation(project(":feature:continue-watching"))
    implementation(project(":feature:downloads"))
    implementation(project(":feature:live-tv"))
    implementation(project(":feature:navigation-drawer"))
    implementation(project(":feature:update-center"))
    implementation(project(":feature:settings"))
    implementation(project(":feature:profile"))
    implementation(project(":feature:subscription"))
    implementation(project(":feature:parental-control"))
    implementation(project(":feature:help-center"))
    implementation(project(":feature:notifications"))
    implementation(project(":core:designsystem"))
    implementation(project(":core:navigation"))
    implementation(project(":core:network"))
    implementation("androidx.navigation:navigation-compose:2.7.7")
    implementation("androidx.activity:activity-compose:1.9.0")
    implementation("androidx.compose.material:material-icons-extended")
}
