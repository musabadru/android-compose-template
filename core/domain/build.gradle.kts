
plugins {
    alias(libs.plugins.image.toolbox.library)
    alias(libs.plugins.image.toolbox.hilt)
}

android.namespace = "com.t8rin.imagetoolbox.core.domain"

dependencies {
    implementation(projects.core.resources)
    testImplementation(libs.junit)
}