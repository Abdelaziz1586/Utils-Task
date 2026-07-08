plugins {
    id("java")
    id("com.gradleup.shadow") version "9.4.3"
}

group = "me.abdelaziz.tasks.utils"
version = "1.0"

repositories {
    mavenCentral()

    maven("https://repo.papermc.io/repository/maven-public/") {
        name = "PaperMC"
    }

    maven("https://repo.extendedclip.com/releases/") {
        name = "PlaceholderAPI"
    }
}

dependencies {
    compileOnly("me.clip:placeholderapi:2.12.3")

    compileOnly("net.kyori:adventure-api:5.2.0")
    compileOnly("net.kyori:adventure-text-minimessage:5.2.0")

    compileOnly("io.papermc.paper:paper-api:26.2.build.+")
}

tasks.shadowJar {
    archiveFileName.set("Utils.jar")
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}