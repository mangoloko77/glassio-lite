pluginManagement {
    repositories { google(); mavenCentral(); gradlePluginPortal() }
    // Resolve the Compose compiler plugin directly from Maven Central.
    // This avoids depending on the Gradle Plugin Portal marker artifact.
    resolutionStrategy {
        eachPlugin {
            if (requested.id.id == "org.jetbrains.kotlin.plugin.compose") {
                useModule("org.jetbrains.kotlin:compose-compiler-gradle-plugin:${requested.version}")
            }
        }
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google(); mavenCentral()
        // NewPipe Extractor (trailers): only that library comes from JitPack.
        maven("https://jitpack.io") { content { includeGroup("com.github.teamnewpipe"); includeGroup("com.github.TeamNewPipe") } }
    }
}
rootProject.name = "GlassLauncher"
include(":app")
