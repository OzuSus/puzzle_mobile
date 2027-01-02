plugins {
    id("ozu.android.feature")
}

android {
    namespace = "ozu.puzzle.feature.game"
}

dependencies {
    implementation(project(":core:engine"))
}
