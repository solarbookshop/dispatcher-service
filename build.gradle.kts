plugins {
  java
  id("org.springframework.boot") version "4.1.0"
  id("io.spring.dependency-management") version "1.1.7"
}

group = "com.solarbookshop"
version = "0.0.1-SNAPSHOT"
description = "Functionality for dispatching orders"

java {
  toolchain {
    languageVersion = JavaLanguageVersion.of(25)
  }
}

repositories {
  mavenCentral()
}

extra["springCloudVersion"] = "2025.1.2"
extra["otelVersion"] = "2.29.0"

dependencies {
  implementation("org.springframework.boot:spring-boot-starter-actuator")
  implementation("org.springframework.cloud:spring-cloud-stream-binder-rabbit")
  implementation("org.springframework.cloud:spring-cloud-starter-config")
  runtimeOnly("io.micrometer:micrometer-registry-prometheus")
  runtimeOnly("io.opentelemetry.javaagent:opentelemetry-javaagent:${property("otelVersion")}")
  testImplementation("org.springframework.boot:spring-boot-starter-actuator-test")
  testImplementation("org.springframework.cloud:spring-cloud-stream-test-binder")
  testImplementation("io.projectreactor:reactor-test")
  testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

dependencyManagement {
  imports {
    mavenBom("org.springframework.cloud:spring-cloud-dependencies:${property("springCloudVersion")}")
  }
}

tasks.withType<Test> {
  useJUnitPlatform()
}

tasks.bootBuildImage {
  builder.set("paketobuildpacks/ubuntu-resolute-builder:latest")
  imageName.set(project.name)
  environment.set(mapOf("BP_JVM_VERSION" to "25"))
}
