import org.jetbrains.kotlin.gradle.dsl.JvmTarget
evaluationDependsOn(":rtmagent")

plugins {
	id("net.fabricmc.fabric-loom")
	`maven-publish`
	id("org.jetbrains.kotlin.jvm") version "2.3.20"
	id("com.gradleup.shadow") version "8.3.0"
}

version = providers.gradleProperty("mod_version").get()
group = providers.gradleProperty("maven_group").get()

base {
	archivesName = providers.gradleProperty("archives_base_name")
}

repositories {

}

dependencies {
	minecraft("com.mojang:minecraft:${providers.gradleProperty("minecraft_version").get()}")
	
	implementation("net.fabricmc:fabric-loader:${providers.gradleProperty("loader_version").get()}")

	implementation("net.fabricmc.fabric-api:fabric-api:${providers.gradleProperty("fabric_api_version").get()}")
	implementation("net.fabricmc:fabric-language-kotlin:${providers.gradleProperty("fabric_kotlin_version").get()}")

	implementation(project(":rtmagent"))
}
val rtmagentJar by project(":rtmagent").tasks.named<Jar>("jar")
val rtmagentShadowJar by project(":rtmagent").tasks.named<com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar>("shadowJar")

tasks.processResources {
	inputs.property("version", version)

	filesMatching("fabric.mod.json") {
		expand("version" to version)
	}

	dependsOn(rtmagentShadowJar)

	from(rtmagentShadowJar.archiveFile.get()) {
		rename { "rtmagent.jar" }
	}
}


tasks.withType<JavaCompile>().configureEach {
	options.release = 25
}

kotlin {
	compilerOptions {
		jvmTarget = JvmTarget.JVM_25
	}
}

java {

	withSourcesJar()

	sourceCompatibility = JavaVersion.VERSION_25
	targetCompatibility = JavaVersion.VERSION_25
}

tasks.jar {
	inputs.property("archivesName", base.archivesName)

	from("LICENSE") {
		rename { "${it}_${base.archivesName.get()}" }
	}
	/*
	dependsOn(rtmagentJar)

	from(rtmagentJar.archiveFile.get()) {
		rename { "rtmagent.jar" }
	}
	 */
}
loom {
	runs {
		named("client") {
			vmArgs("--add-modules=jdk.attach")
			vmArgs("-Djdk.attach.allowAttachSelf=true")
			vmArgs("-XX:+EnableDynamicAgentLoading")
		}
		named("server") {
			vmArgs("--add-modules=jdk.attach")
			vmArgs("-Djdk.attach.allowAttachSelf=true")
			vmArgs("-XX:+EnableDynamicAgentLoading")
		}
	}
}
publishing {
	publications {
		register<MavenPublication>("mavenJava") {
			artifactId = base.archivesName.get()
			from(components["java"])
		}
	}

	repositories {

	}
}
