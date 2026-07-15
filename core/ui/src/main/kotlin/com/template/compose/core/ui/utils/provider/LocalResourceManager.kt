
package com.template.compose.core.ui.utils.provider

import androidx.compose.runtime.compositionLocalOf
import com.template.compose.core.domain.resource.ResourceManager

val LocalResourceManager = compositionLocalOf<ResourceManager> { error("ResourceManager") }