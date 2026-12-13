plugins {
    alias(libs.plugins.kotlinMultiplatform) apply false
    alias(libs.plugins.dokka)
    alias(libs.plugins.kover)
    alias(libs.plugins.ktlint) apply false
    alias(libs.plugins.kotlinBinaryCompatibilityValidator) apply false
}

dependencies {
    dokka(project(":core"))
    dokka(project(":test"))
}

kover {
    useJacoco()
}
