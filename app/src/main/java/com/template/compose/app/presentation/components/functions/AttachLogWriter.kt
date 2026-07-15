
package com.template.compose.app.presentation.components.functions

import com.template.compose.app.presentation.components.ImageToolboxApplication
import com.template.compose.core.resources.R
import com.template.compose.core.ui.utils.helper.DeviceInfo
import com.template.compose.core.utils.Logger
import com.template.compose.core.utils.attachLogWriter


internal fun ImageToolboxApplication.attachLogWriter() {
    Logger.attachLogWriter(
        context = this@attachLogWriter,
        fileProvider = getString(R.string.file_provider),
        logsFilename = "image_toolbox_logs.txt",
        startupLog = Logger.Log(
            tag = "Device Info",
            message = "--${DeviceInfo.get()}--",
            level = Logger.Level.Info
        ),
        errorHandler = analyticsManager::sendReport,
        isSyncCreate = false
    )
}