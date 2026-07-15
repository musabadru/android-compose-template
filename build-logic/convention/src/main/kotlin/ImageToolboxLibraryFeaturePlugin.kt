
import com.template.compose.configureDetekt
import com.template.compose.core
import com.template.compose.crash
import com.template.compose.data
import com.template.compose.di
import com.template.compose.domain
import com.template.compose.implementation
import com.template.compose.projects
import com.template.compose.resources
import com.template.compose.settings
import com.template.compose.ui
import io.gitlab.arturbosch.detekt.extensions.DetektExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.getByType

@Suppress("UNUSED")
class ImageToolboxLibraryFeaturePlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            configureDetekt(extensions.getByType<DetektExtension>())
            dependencies {
                implementation(projects.core.data)
                implementation(projects.core.ui)
                implementation(projects.core.domain)
                implementation(projects.core.resources)
                implementation(projects.core.settings)
                implementation(projects.core.di)
                implementation(projects.core.crash)
            }
        }
    }
}