import java.util.Properties

rootProject.name = "tossling-jvm"

pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()
        google()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

val local = Properties().apply { file("local.properties").takeIf { it.isFile }?.reader()?.use(::load) }
val protocol = file(local.getProperty("tossling.protocol") ?: "external/tossling-protocol")

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        mavenCentral()
        google()
    }
}

include(":protocol")
project(":protocol").projectDir = protocol.resolve("kotlin")
include(":app")
