
package com.template.compose.feature.settings.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import com.template.compose.core.resources.Icons
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.Snowflake
import com.template.compose.core.settings.domain.model.SnowfallMode
import com.template.compose.core.settings.presentation.provider.LocalSettingsState
import com.template.compose.core.ui.utils.state.derivedValueOf
import com.template.compose.core.ui.widget.enhanced.EnhancedButtonGroup
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import com.template.compose.core.ui.widget.modifier.container
import com.template.compose.core.ui.widget.text.TitleItem

@Composable
fun SnowfallModeSettingItem(
    onValueChange: (SnowfallMode) -> Unit,
    shape: Shape = ShapeDefaults.center,
    modifier: Modifier = Modifier.padding(horizontal = 8.dp)
) {
    val settingsState = LocalSettingsState.current
    val value = settingsState.snowfallMode
    val entries = SnowfallMode.entries

    Column(
        modifier = modifier.container(shape = shape)
    ) {
        TitleItem(
            text = stringResource(R.string.snowfall_mode),
            icon = Icons.Outlined.Snowflake,
            iconEndPadding = 14.dp,
            modifier = Modifier
                .padding(horizontal = 12.dp)
                .padding(top = 8.dp)
        )
        EnhancedButtonGroup(
            enabled = true,
            itemCount = entries.size,
            title = {},
            modifier = Modifier.fillMaxWidth(),
            isScrollable = false,
            selectedIndex = derivedValueOf(value) {
                entries.indexOfFirst { it::class.isInstance(value) }
            },
            activeButtonColor = MaterialTheme.colorScheme.surfaceContainerHighest,
            inactiveButtonColor = MaterialTheme.colorScheme.surfaceContainer,
            itemContent = {
                Text(stringResource(entries[it].getTitle()))
            },
            onIndexChange = {
                onValueChange(entries[it])
            }
        )
    }
}

private fun SnowfallMode.getTitle(): Int = when (this) {
    SnowfallMode.Auto -> R.string.auto
    SnowfallMode.Enabled -> R.string.enabled
    SnowfallMode.Disabled -> R.string.disabled
}