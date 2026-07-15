
plugins {
    alias(libs.plugins.image.toolbox.library)
    alias(libs.plugins.image.toolbox.compose)
}

android.namespace = "com.t8rin.dynamic.theme"


dependencies {
    implementation(projects.core.resources)

    implementation(libs.androidx.palette.ktx)
    implementation(libs.materialKolor)
}