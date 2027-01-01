plugins {
    `kotlin-dsl`
}

dependencies {
    implementation(libs.gradle.android)
    implementation(libs.gradle.compose.compiler)
    implementation(libs.gradle.kotlin)
    implementation(libs.gradle.ktlint)
}
