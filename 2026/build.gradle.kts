plugins {
    kotlin("jvm") version "2.4.21"
    application
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(26)
}

tasks.test {
    useJUnitPlatform()
}

tasks.register<JavaExec>("dayOne") {
    group = "execution"
    description = "Run day one"
    classpath = sourceSets["main"].runtimeClasspath
    mainClass = "org.example.DayOneKt"
}
