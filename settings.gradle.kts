pluginManagement {
    repositories {
        val composeNativeMavenRepo =
            providers.gradleProperty("composeNativeMavenRepo")
                .orElse(providers.environmentVariable("COMPOSE_NATIVE_MAVEN_REPO"))
                .orNull
        if (!composeNativeMavenRepo.isNullOrBlank()) {
            maven {
                url = uri(file(composeNativeMavenRepo))
                content {
                    includeGroupByRegex("""dev\.brahmkshatriya\.(compose|androidx)(\..*)?""")
                }
            }
        }
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    @Suppress("UnstableApiUsage")
    repositories {
        val composeNativeMavenRepo =
            providers.gradleProperty("composeNativeMavenRepo")
                .orElse(providers.environmentVariable("COMPOSE_NATIVE_MAVEN_REPO"))
                .orNull
        if (!composeNativeMavenRepo.isNullOrBlank()) {
            maven {
                url = uri(file(composeNativeMavenRepo))
                content {
                    includeGroupByRegex("""dev\.brahmkshatriya\.(compose|androidx)(\..*)?""")
                }
            }
        }
        google()
        mavenCentral()
        maven("https://packages.jetbrains.team/maven/p/cmp/dev") {
            content { includeGroup("org.jetbrains.skiko") }
        }
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

rootProject.name = "Echo"
include(":client")
include(":apps:android")
include(":apps:desktop")
include(":apps:ios")
include(":apps:web")

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")
