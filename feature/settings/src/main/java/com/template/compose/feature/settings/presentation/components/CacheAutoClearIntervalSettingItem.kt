
package com.template.compose.feature.settings.presentation.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.template.compose.core.resources.Icons
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.AvTimer
import com.template.compose.core.resources.icons.MiniEdit
import com.template.compose.core.resources.icons.RadioButtonChecked
import com.template.compose.core.resources.icons.RadioButtonUnchecked
import com.template.compose.core.resources.icons.Schedule
import com.template.compose.core.resources.utils.animation.animateColorAsState
import com.template.compose.core.settings.domain.model.CacheAutoClearInterval
import com.template.compose.core.settings.presentation.provider.LocalSettingsState
import com.template.compose.core.ui.theme.takeColorFromScheme
import com.template.compose.core.ui.utils.provider.SafeLocalContainerColor
import com.template.compose.core.ui.widget.enhanced.EnhancedButton
import com.template.compose.core.ui.widget.enhanced.EnhancedModalBottomSheet
import com.template.compose.core.ui.widget.enhanced.enhancedVerticalScroll
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import com.template.compose.core.ui.widget.preferences.PreferenceItem
import com.template.compose.core.ui.widget.text.TitleItem

@Composable
fun CacheAutoClearIntervalSettingItem(
    onValueChange: (CacheAutoClearInterval) -> Unit,
    shape: Shape = ShapeDefaults.bottom,
    modifier: Modifier = Modifier.padding(horizontal = 8.dp)
) {
    val settingsState = LocalSettingsState.current
    var showSheet by rememberSaveable {
        mutableStateOf(false)
    }

    PreferenceItem(
        modifier = modifier,
        title = stringResource(R.string.cache_auto_clear_interval),
        startIcon = Icons.Outlined.AvTimer,
        subtitle = settingsState.cacheAutoClearInterval.title(),
        onClick = {
            showSheet = true
        },
        shape = shape,
        endIcon = Icons.Rounded.MiniEdit,
        enabled = settingsState.clearCacheOnLaunch
    )

    EnhancedModalBottomSheet(
        visible = showSheet,
        onDismiss = { showSheet = it },
        title = {
            TitleItem(
                text = stringResource(R.string.cache_auto_clear_interval),
                icon = Icons.Outlined.Schedule
            )
        },
        confirmButton = {
            EnhancedButton(
                onClick = {
                    showSheet = false
                },
                containerColor = MaterialTheme.colorScheme.secondaryContainer
            ) {
                Text(stringResource(R.string.close))
            }
        }
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(4.dp),
            modifier = Modifier
                .enhancedVerticalScroll(rememberScrollState())
                .padding(8.dp)
        ) {
            CacheAutoClearInterval.entries.forEachIndexed { index, interval ->
                val selected = interval == settingsState.cacheAutoClearInterval
                val itemShape = ShapeDefaults.byIndex(
                    index = index,
                    size = CacheAutoClearInterval.entries.size
                )

                PreferenceItem(
                    onClick = { onValueChange(interval) },
                    title = interval.title(),
                    containerColor = takeColorFromScheme {
                        if (selected) secondaryContainer
                        else SafeLocalContainerColor
                    },
                    shape = itemShape,
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(
                            width = settingsState.borderWidth,
                            color = animateColorAsState(
                                if (selected) {
                                    MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.5f)
                                } else Color.Transparent
                            ).value,
                            shape = itemShape
                        ),
                    endIcon = if (selected) {
                        Icons.Rounded.RadioButtonChecked
                    } else {
                        Icons.Rounded.RadioButtonUnchecked
                    }
                )
            }
        }
    }
}

@Composable
private fun CacheAutoClearInterval.title(): String = stringResource(
    when (this) {
        CacheAutoClearInterval.OnAppLaunch -> R.string.cache_auto_clear_on_app_launch
        CacheAutoClearInterval.Day -> R.string.cache_auto_clear_after_day
        CacheAutoClearInterval.Week -> R.string.cache_auto_clear_after_week
        CacheAutoClearInterval.Month -> R.string.cache_auto_clear_after_month
    }
)