
package com.template.compose.app.presentation.components

import com.template.compose.app.presentation.components.functions.attachLogWriter
import com.template.compose.app.presentation.components.functions.injectBaseComponent
import com.template.compose.app.presentation.components.functions.setupFlags
import com.template.compose.app.presentation.components.utils.isMain
import com.template.compose.core.crash.presentation.components.applyGlobalExceptionHandler
import com.template.compose.core.domain.coroutines.AppScope
import com.template.compose.core.domain.remote.AnalyticsManager
import com.template.compose.core.domain.saving.KeepAliveService
import com.template.compose.core.resources.emoji.Emoji.initEmoji
import com.template.compose.core.ui.utils.ComposeApplication
import com.template.compose.core.utils.initAppContext
import dagger.hilt.android.HiltAndroidApp
import io.ktor.client.HttpClient
import javax.inject.Inject


@HiltAndroidApp
class ImageToolboxApplication : ComposeApplication() {

    @Inject
    lateinit var keepAliveService: KeepAliveService

    @Inject
    lateinit var appScope: AppScope

    @Inject
    lateinit var httpClient: HttpClient

    @Inject
    lateinit var analyticsManager: AnalyticsManager

    private var isSetupCompleted: Boolean = false

    override fun onCreate() {
        super.onCreate()
        runSetup()
    }

    override fun runSetup() {
        if (isSetupCompleted) return

        if (isMain()) {
            setupFlags()
            initAppContext()
            initEmoji()
            attachLogWriter()
            applyGlobalExceptionHandler()
            injectBaseComponent()

            isSetupCompleted = true
        }
    }

}