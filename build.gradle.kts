plugins {
    java
    id("org.springframework.boot") version "3.5.9" apply false
}

group = "com.zoop"
version = "0.0.1-SNAPSHOT"
description = "Link collection app (Zoop)"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(17)
    }
}

allprojects {
    repositories {
        mavenCentral()
    }
}

subprojects {
    apply(plugin = "java")

    dependencies {
        // Spring Boot BOM (version alignment for starters, lombok, etc.)
        implementation(platform("org.springframework.boot:spring-boot-dependencies:3.5.9"))
        annotationProcessor(platform("org.springframework.boot:spring-boot-dependencies:3.5.9"))
        testImplementation(platform("org.springframework.boot:spring-boot-dependencies:3.5.9"))

        testImplementation("org.springframework.boot:spring-boot-starter-test")
        testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    }

    tasks.withType<Test> {
        useJUnitPlatform()
    }
}