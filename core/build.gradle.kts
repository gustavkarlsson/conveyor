plugins {
    id("conveyor.kmp-library")
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            api(libs.kotlinCoroutines.core)
        }
        commonTest.dependencies {
            implementation(project(":test"))
            implementation(libs.kotest.engine)
            implementation(libs.kotest.assertions)
        }
        jvmTest.dependencies {
            implementation(libs.kotest.jvm)
        }
    }
}
