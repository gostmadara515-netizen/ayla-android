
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
    }
}

rootProject.name = "AYLA"
include(":app")
plugins {
    id("com.android.application") version "8.7.3" apply false

    id("org.jetbrains.kotlin.android") version "2.0.21" apply false

    id("org.jetbrains.kotlin.plugin.compose") version "2.0.21" apply false
}
