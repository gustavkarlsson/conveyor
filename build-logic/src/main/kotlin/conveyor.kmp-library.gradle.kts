import org.jlleitschuh.gradle.ktlint.reporter.ReporterType

plugins {
    id("org.jetbrains.kotlin.multiplatform")
    id("org.jetbrains.kotlinx.binary-compatibility-validator")
    id("org.jetbrains.dokka")
    id("org.jlleitschuh.gradle.ktlint")
    `maven-publish`
}

kotlin {
    explicitApi()
    jvmToolchain(17)
    jvm()
    js {
        browser()
        nodejs()
    }
    sourceSets {
        all {
            languageSettings.optIn("kotlin.RequiresOptIn")
            languageSettings.optIn("se.gustavkarlsson.conveyor.InternalConveyorApi")
            languageSettings.optIn("kotlinx.coroutines.ExperimentalForInheritanceCoroutinesApi")
            if (name.contains("test", ignoreCase = true)) {
                languageSettings.optIn("kotlinx.coroutines.FlowPreview")
                languageSettings.optIn("kotlinx.coroutines.ExperimentalCoroutinesApi")
            }
        }
    }
}

ktlint {
    reporters {
        reporter(ReporterType.CHECKSTYLE)
    }
}

tasks.named<Test>("jvmTest") {
    useJUnitPlatform()
    filter {
        isFailOnNoMatchingTests = false
    }
    testLogging {
        exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
    }
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            groupId = "se.gustavkarlsson.conveyor"
            artifactId = "${rootProject.name}-${project.name}"
            version = "1.0-SNAPSHOT"
            artifact(tasks["jvmSourcesJar"])
            artifact(tasks["jvmJar"])
        }
    }
}

apiValidation {
    nonPublicMarkers.add("se.gustavkarlsson.conveyor.InternalConveyorApi")
}
