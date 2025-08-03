plugins {
    id ("java")
    id ("io.qameta.allure") version "2.11.2"
}

group = "org.example"
version = "1.0-SNAPSHOT"
var allureVersion = "2.27.0"

repositories {
    mavenCentral()
}

dependencies {

    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testImplementation ("io.appium:java-client:9.2.2")
    testImplementation ("org.junit.jupiter:junit-jupiter-api:5.10.2")
    testRuntimeOnly ("org.junit.jupiter:junit-jupiter-engine:5.10.2")
    testImplementation ("org.slf4j:slf4j-simple:2.0.13")
    testImplementation ("org.aeonbits.owner:owner:1.0.12")
    testImplementation(platform("io.qameta.allure:allure-bom:$allureVersion"))
    testImplementation("io.qameta.allure:allure-junit5")
}

tasks {
    // Use the native JUnit support of Gradle.
    "test"(Test::class) {
        useJUnitPlatform()
    }
}

allure {
    report {
        version.set(allureVersion)
    }
    adapter {
        aspectjWeaver.set(false)
        frameworks {
            junit5 {
                adapterVersion.set(allureVersion)
            }
        }
    }
}