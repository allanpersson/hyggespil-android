pluginManagement {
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
        // TwelveTesters SDK (kun til closed testing) publiceres på JitPack.
        maven { url = uri("https://jitpack.io") }
    }
}

rootProject.name = "Hyggespil"
include(":app")
