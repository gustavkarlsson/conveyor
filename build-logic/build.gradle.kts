plugins {
    `kotlin-dsl`
}

dependencies {
    compileOnly(libs.kotlinGradlePlugin)
    compileOnly(libs.dokkaGradlePlugin)
    compileOnly(libs.ktlintGradlePlugin)
    compileOnly(libs.kotlinBinaryCompatibilityValidatorGradlePlugin)
}
