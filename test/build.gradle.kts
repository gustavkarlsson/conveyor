plugins {
    id("conveyor.kmp-library")
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(project(":core"))
            api(libs.kotlinCoroutines.core)
        }
    }
}
