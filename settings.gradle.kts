pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        // settings.gradle.kts line 19 (Change 'url "..."' to 'url = "..."')
        maven { url = uri("https://jitpack.io") } // <-- The alternative fix
    }
}

rootProject.name = "QKart"
include(":app")
 