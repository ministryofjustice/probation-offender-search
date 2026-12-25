import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
  id("uk.gov.justice.hmpps.gradle-spring-boot") version "11.1.6"
  kotlin("plugin.spring") version "2.5.0"
}

// Override the Spring Boot-managed version to fix CVE-2026-124077.
extra["commons-codec.version"] = "1.23.0"

dependencies {
  annotationProcessor("org.springframework.boot:spring-boot-configuration-processor")

  implementation("org.springframework.boot:spring-boot-starter-webflux")
  implementation("org.springframework.boot:spring-boot-starter-reactor-netty")
  implementation("org.springframework.data:spring-data-jpa")
  implementation("org.opensearch.client:spring-data-opensearch-starter:3.2.0") {
    constraints {
      implementation("com.github.luben:zstd-jni:1.6.0-2") {
        because("Fix CVE-2026-87795, CVE-2026-87823, CVE-2026-87824, CVE-2026-87825, CVE-2026-87877, CVE-2026-90560 and CVE-2026-90852")
      }
    }
  }
  implementation("org.opensearch.client:opensearch-java:3.11.1") {
    constraints {
      implementation("org.eclipse.parsson:parsson:1.1.9") {
        because("Fix CVE-2026-9563 found in 1.1.7")
      }
    }
  }
  implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:3.3.0")
  implementation("io.sentry:sentry-spring-boot-4:8.69.1")
  implementation("uk.gov.justice.service.hmpps:hmpps-kotlin-spring-boot-starter:3.1.0")
  implementation("uk.gov.justice.service.hmpps:hmpps-sqs-spring-boot-starter:7.7.0")
  implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0")
  implementation("io.opentelemetry.instrumentation:opentelemetry-instrumentation-annotations:2.34.0")
  implementation("io.opentelemetry:opentelemetry-extension-kotlin")
  implementation("io.flipt:flipt-client-java:1.4.0") {
    exclude("org.apache.httpcomponents", "httpclient")
  }

  testImplementation("io.jsonwebtoken:jjwt-impl:0.13.0")
  testImplementation("io.jsonwebtoken:jjwt-jackson:0.13.0")
  testImplementation("org.springframework.security:spring-security-test")
  testImplementation("org.junit.vintage:junit-vintage-engine")
  testImplementation("org.wiremock:wiremock-standalone:3.13.3")
  testImplementation("net.javacrumbs.json-unit:json-unit-assertj:6.4.1")
  testImplementation("org.awaitility:awaitility-kotlin")
  testImplementation(platform("io.rest-assured:rest-assured-bom:7.0.1"))
  testImplementation("io.rest-assured:json-path-gpath")
  testImplementation("io.rest-assured:xml-path-gpath")
  testImplementation("io.rest-assured:spring-mock-mvc")
  testImplementation("io.swagger.parser.v3:swagger-parser-v3:2.1.49")
  testImplementation("org.opensearch:opensearch-testcontainers:4.1.1")
  testImplementation("org.testcontainers:testcontainers-junit-jupiter:2.0.5")
}

java.toolchain.languageVersion.set(JavaLanguageVersion.of(25))
kotlin.compilerOptions.jvmTarget.set(JvmTarget.JVM_25)

// Disable ktlint in favour of IntelliJ formatting
configure<org.jlleitschuh.gradle.ktlint.KtlintExtension> {
  filter {
    exclude("**/*")
  }
}
