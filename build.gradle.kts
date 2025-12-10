plugins {
    kotlin("jvm") version "2.2.21"
    id("io.ktor.plugin") version "3.3.2"
    application
    kotlin("plugin.serialization") version "2.2.21"
}

group = "com.carlos"
version = "0.0.1"

application {
    mainClass.set("com.carlos.MainKt")
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("io.ktor:ktor-server-core-jvm:3.3.2")
    implementation("io.ktor:ktor-server-netty-jvm:3.3.2")
    implementation("io.ktor:ktor-server-content-negotiation-jvm:3.3.2")
    implementation("io.ktor:ktor-serialization-kotlinx-json-jvm:3.3.2")
    implementation("ch.qos.logback:logback-classic:1.4.14")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.10.1")
    testImplementation("io.ktor:ktor-server-test-host:3.3.2")
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit:2.2.21")
}
