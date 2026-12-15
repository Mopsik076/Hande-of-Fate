import org.jetbrains.compose.desktop.application.dsl.TargetFormat

plugins {
    kotlin("jvm") version "2.2.20"
    id("org.jetbrains.kotlin.plugin.compose") version "2.2.20"
    id("org.jetbrains.compose") version "1.9.0"
}

group = "com.rukasudby"
version = "1.0.0"

repositories {
    mavenCentral()
    google()
}

dependencies {
    implementation(compose.desktop.currentOs)
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(17)
}

// Арт общий с веб-версией: берём его из public/art, чтобы не хранить вторую копию в ресурсах.
// Если папки нет (например, распакован только архив с кодом), сборка всё равно пройдёт,
// а арт можно положить в src/main/resources/art.
tasks.processResources {
    val shared = layout.projectDirectory.dir("../../public/art").asFile
    if (shared.isDirectory) {
        from(shared) {
            into("art")
        }
    }
}

tasks.test {
    useJUnitPlatform()
}

compose.desktop {
    application {
        mainClass = "com.rukasudby.MainKt"
        nativeDistributions {
            targetFormats(TargetFormat.Deb, TargetFormat.Dmg, TargetFormat.Msi)
            packageName = "RukaSudby"
            packageVersion = "1.0.0"
        }
    }
}
