
package com.template.compose.feature.settings.presentation.components

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.template.compose.core.domain.utils.humanFileSize
import com.template.compose.core.resources.Icons
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.Speed
import com.template.compose.core.settings.presentation.provider.LocalSettingsState
import com.template.compose.core.ui.widget.enhanced.EnhancedSliderItem
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import kotlinx.collections.immutable.toPersistentMap
import kotlin.math.abs
import kotlin.math.roundToInt

@Composable
fun CacheAutoClearLimitSettingItem(
    onValueChange: (Long) -> Unit,
    shape: Shape = ShapeDefaults.center,
    modifier: Modifier = Modifier.padding(horizontal = 8.dp)
) {
    val settingsState = LocalSettingsState.current
    var selectedIndex by remember(settingsState.cacheAutoClearLimitBytes) {
        mutableIntStateOf(settingsState.cacheAutoClearLimitBytes.closestCacheLimitIndex())
    }

    val valuesPreviewMapping = remember {
        CacheLimits.mapIndexed { index, bytes ->
            index.toFloat() to humanFileSize(bytes)
        }.toMap().toPersistentMap()
    }

    EnhancedSliderItem(
        value = selectedIndex,
        title = stringResource(R.string.cache_auto_clear_limit),
        modifier = modifier,
        icon = Icons.Outlined.Speed,
        valueRange = 0f..CacheLimits.lastIndex.toFloat(),
        onValueChange = {
            selectedIndex = it.toCacheLimitIndex()
        },
        onValueChangeFinished = {
            onValueChange(CacheLimits[selectedIndex])
        },
        steps = CacheLimits.size - 2,
        internalStateTransformation = Float::toCacheLimitIndex,
        shape = shape,
        valueTextTapEnabled = false,
        valuesPreviewMapping = valuesPreviewMapping,
        enabled = settingsState.clearCacheOnLaunch,
        canInputValue = false
    )
}

private fun Long.closestCacheLimitIndex(): Int = CacheLimits.indices.minByOrNull { index ->
    abs(CacheLimits[index] - this)
} ?: 0

private fun Float.toCacheLimitIndex(): Int = roundToInt().coerceIn(CacheLimits.indices)

private val CacheLimits = listOf(
    20L * 1024 * 1024,
    50L * 1024 * 1024,
    100L * 1024 * 1024,
    250L * 1024 * 1024,
    500L * 1024 * 1024,
    1024L * 1024 * 1024,
    2L * 1024 * 1024 * 1024
)