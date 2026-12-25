rootProject.name = "Localina"
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

@Suppress("UnstableApiUsage")
pluginManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

@Suppress("UnstableApiUsage")
dependencyResolutionManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
    }
}

include(":library")

// Example app modules
val exampleAppModules = setOf("android", "desktop", "web", "compose")
exampleAppModules.forEach { module ->
    include(":example:$module")
}

/*
 * Every build output goes under .build: the root project to .build/project, and each module to
 * .build/<path>, for example .build/library and .build/example-web.
 */
gradle.beforeProject {
    val directory = if (path == ":") "project" else path.removePrefix(":").replace(':', '-')
    layout.buildDirectory.set(rootProject.layout.projectDirectory.dir(".build/$directory"))
}