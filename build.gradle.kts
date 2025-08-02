plugins {
    kotlin("jvm") version "2.1.20"
    `maven-publish`
}

group = "com.github.braiso-22.giorno"
version = "1.0.0"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation("org.jetbrains.kotlin:kotlin-test")
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.10.2")
}

tasks.test {
    useJUnitPlatform()
}

kotlin {
    jvmToolchain(17)
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            groupId = "com.github.braiso-22"
            artifactId = "Giorno"
            version = project.version.toString()

            from(components["java"])
        }
    }
}