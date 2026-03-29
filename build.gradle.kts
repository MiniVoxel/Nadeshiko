// root build.gradle.kts
plugins {
    kotlin("jvm") version "2.3.20" apply false
    id("net.fabricmc.fabric-loom") version "1.15.5" apply false
}
subprojects {
    repositories {
        mavenCentral()
    }
}