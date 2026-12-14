import java.util.Locale

plugins {
    alias(libs.plugins.kotlin.jvm)
    application
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    testImplementation(libs.bundles.kotest)
}

kotlin {
    jvmToolchain(26)
}

tasks.test {
    useJUnitPlatform()
}

fun String.capitalize() = replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString() }

fun registerDay(day: String) {
    val capitalizedDay = day.capitalize()
    tasks.register<JavaExec>("day$capitalizedDay") {
        group = "execution"
        description = "Run day $day"
        classpath = sourceSets["main"].runtimeClasspath
        mainClass = "org.example.Day${capitalizedDay}Kt"
    }
}

listOf(
    "one",
    "three",
    "four",
    "five",
    "six",
    "seven",
    "eight"
).forEach(::registerDay)
