
package com.template.compose.app.presentation.components.functions

import com.template.compose.app.presentation.components.ImageToolboxApplication
import com.template.compose.core.ui.utils.BaseComponent

internal fun ImageToolboxApplication.injectBaseComponent() = BaseComponent.inject(keepAliveService)