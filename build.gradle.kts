plugins {
    kotlin("jvm") version "2.3.21"
}

group = "com.michel.djprepstudio"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {

    testImplementation(kotlin("test"))

    implementation("net.jthink:jaudiotagger:3.0.1")

}

kotlin {
    jvmToolchain(17)
}

tasks.test {
    useJUnitPlatform()
}