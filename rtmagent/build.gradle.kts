import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar

plugins {
    kotlin("jvm") version "2.3.20"
    id("com.gradleup.shadow") version "8.3.0"
    java
}

group = "net.mini.nadeshiko"
version = "0.0.1"

val agentRuntime by configurations.creating {
    isCanBeResolved = true
    isCanBeConsumed = false
}
repositories {
    mavenCentral()
}

dependencies {
    implementation(kotlin("stdlib"))
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
    withSourcesJar()
    withJavadocJar()
}

tasks.jar {
    archiveBaseName.set("rtmagent")
    from(sourceSets.main.get().output)
    manifest {
        attributes(
            "Agent-Class" to "net.mini.nadeshiko.agent.AgentMain",
            "Premain-Class" to "net.mini.nadeshiko.agent.AgentMain",
            "Can-Redefine-Classes" to "true",
            "Can-Retransform-Classes" to "true"
        )
    }
}

tasks.named<ShadowJar>("shadowJar") {
    archiveBaseName.set("rtmagent")
    archiveClassifier.set("all")

    from(sourceSets.main.get().output)

    configurations = listOf(agentRuntime)

    mergeServiceFiles()

    manifest {
        attributes(
            "Agent-Class" to "net.mini.nadeshiko.agent.AgentMain",
            "Premain-Class" to "net.mini.nadeshiko.agent.AgentMain",
            "Can-Redefine-Classes" to "true",
            "Can-Retransform-Classes" to "true"
        )
    }
}