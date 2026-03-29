import org.jetbrains.kotlin.gradle.dsl.JvmTarget
evaluationDependsOn(":nadeshiko")

plugins {
    kotlin("jvm") version "2.3.20"
    java
}

group = "net.mini.testplugin"
version = "1.0.0"

repositories {
    mavenCentral()
}

dependencies {
    implementation(kotlin("stdlib"))
    implementation(project(":nadeshiko"))
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_25
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.release = 25
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
    withSourcesJar()
}

tasks.jar {
    archiveBaseName.set("testplugin")
    archiveVersion.set(version.toString())
    from(sourceSets.main.get().output)
}
repositories {
    maven("https://maven.fabricmc.net/")
    mavenCentral()
}

val copyPluginJar by tasks.registering(Copy::class) {
    dependsOn(tasks.jar)
    val outputJar = tasks.named<Jar>("jar").get().archiveFile
    from(outputJar)
    into(file("../nadeshiko/run/nadeshiko/plugins"))
    rename { "testplugin-${version}.jar" }
}

tasks.build {
    dependsOn(copyPluginJar)
}

project(":nadeshiko").tasks.named("runClient") {
    dependsOn(copyPluginJar)
}