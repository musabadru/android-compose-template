
package com.template.compose.feature.settings.presentation.components

import androidx.compose.foundation.layout.padding
import com.template.compose.core.resources.Icons
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.VolunteerActivism
import com.template.compose.core.settings.presentation.model.isFirstLaunch
import com.template.compose.core.settings.presentation.provider.LocalSettingsState
import com.template.compose.core.ui.theme.blend
import com.template.compose.core.ui.widget.icon_shape.LocalIconShapeContainerColor
import com.template.compose.core.ui.widget.icon_shape.LocalIconShapeContentColor
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import com.template.compose.core.ui.widget.modifier.pulsate
import com.template.compose.core.ui.widget.preferences.PreferenceItem
import com.template.compose.feature.settings.presentation.components.additional.DonateSheet

@Composable
fun DonateSettingItem(
    shape: Shape = ShapeDefaults.bottom
) {
    val settingsState = LocalSettingsState.current
    var showDonateSheet by rememberSaveable { mutableStateOf(false) }

    CompositionLocalProvider(
        LocalIconShapeContentColor provides MaterialTheme.colorScheme.onTertiaryContainer,
        LocalIconShapeContainerColor provides MaterialTheme.colorScheme.tertiaryContainer.blend(
            color = MaterialTheme.colorScheme.tertiary,
            fraction = if (settingsState.isNightMode) 0.2f else 0.1f
        )
    ) {
        PreferenceItem(
            modifier = Modifier
                .pulsate(
                    range = 0.98f..1.02f,
                    enabled = settingsState.isFirstLaunch()
                )
                .padding(horizontal = 8.dp),
            shape = shape,
            containerColor = MaterialTheme.colorScheme.tertiaryContainer,
            contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
            title = stringResource(R.string.donation),
            subtitle = stringResource(R.string.donation_sub),
            startIcon = Icons.Outlined.VolunteerActivism,
            onClick = {
                showDonateSheet = true
            },
            overrideIconShapeContentColor = true
        )
    }
    DonateSheet(
        visible = showDonateSheet,
        onDismiss = { showDonateSheet = false }
    )
}