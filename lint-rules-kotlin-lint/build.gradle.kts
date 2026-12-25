plugins {
  id("org.jetbrains.kotlin.jvm")
  id("com.vanniktech.maven.publish")
}

kotlin {
  jvmToolchain(21)
}

dependencies {
  compileOnly(libs.lint.api)
}

dependencies {
  compileOnly(libs.lint.api)
}

dependencies {
  testImplementation(libs.junit)
  testImplementation(libs.lint.core)
  testImplementation(libs.lint.tests)
}

tasks.withType(Jar::class.java).configureEach {
  manifest.attributes["Lint-Registry-v2"] = "com.vanniktech.lintrules.kotlin.IssueRegistry"
}
