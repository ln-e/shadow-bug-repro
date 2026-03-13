plugins {
    java
    kotlin("jvm") version "1.9.22" apply false
    id("com.gradleup.shadow") version "9.0.0-beta12" apply false
}

subprojects {
    apply(plugin = "java")
    apply(plugin = "org.jetbrains.kotlin.jvm")

    repositories {
        mavenCentral()
    }

    // Every subproject gets a custom 'api' source set.
    sourceSets {
        val api by creating
        val main by getting {
            compileClasspath += api.output
            runtimeClasspath += api.output
        }
    }
}
