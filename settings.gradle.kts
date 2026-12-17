pluginManagement {
    includeBuild("build-logic")
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "StreamingVOD"

include(":app", ":native:android")

include(":platform:phone", ":platform:tv", ":platform:shared")

include(
    ":core:common",
    ":core:designsystem",
    ":core:mvi",
    ":core:navigation",
    ":core:network",
    ":core:api-contract",
    ":core:database",
    ":core:datastore",
    ":core:security",
    ":core:media",
    ":core:image",
    ":core:analytics",
    ":core:logging",
    ":core:connectivity",
    ":core:permissions",
    ":core:downloads",
    ":core:background",
    ":core:localization",
    ":core:testing"
)

include(
    ":feature:splash",
    ":feature:onboarding",
    ":feature:auth",
    ":feature:home",
    ":feature:discover",
    ":feature:search",
    ":feature:catalog",
    ":feature:detail",
    ":feature:player",
    ":feature:mylist",
    ":feature:continue-watching",
    ":feature:downloads",
    ":feature:live-tv",
    ":feature:navigation-drawer",
    ":feature:update-center",
    ":feature:settings",
    ":feature:profile",
    ":feature:subscription",
    ":feature:parental-control",
    ":feature:help-center",
    ":feature:notifications"
)
