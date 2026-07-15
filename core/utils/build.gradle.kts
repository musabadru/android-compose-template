
plugins {
    alias(libs.plugins.image.toolbox.library)
    alias(libs.plugins.image.toolbox.compose)
    alias(libs.plugins.image.toolbox.hilt)
}

android.namespace = "com.template.compose.core.utils"

dependencies {
    implementation(projects.core.domain)
    implementation(projects.core.resources)
    implementation(projects.core.settings)
    implementation(libs.androidx.documentfile)
}