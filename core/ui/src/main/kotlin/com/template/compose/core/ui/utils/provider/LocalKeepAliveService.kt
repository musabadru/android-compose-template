
package com.template.compose.core.ui.utils.provider

import androidx.compose.runtime.compositionLocalOf
import com.template.compose.core.domain.saving.KeepAliveService

val LocalKeepAliveService = compositionLocalOf<KeepAliveService> { error("No KeepAlive") }