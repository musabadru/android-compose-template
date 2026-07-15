
package com.template.compose.feature.settings.presentation.components

import androidx.compose.foundation.layout.padding
import com.template.compose.core.resources.Icons
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.License
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import com.template.compose.core.ui.widget.preferences.PreferenceItem

@Composable
fun OpenSourceLicensesSettingItem(
    shape: Shape = ShapeDefaults.center,
    modifier: Modifier = Modifier.padding(horizontal = 8.dp),
    onClick: () -> Unit
) {
    PreferenceItem(
        shape = shape,
        modifier = modifier,
        title = stringResource(R.string.open_source_licenses),
        subtitle = stringResource(R.string.open_source_licenses_sub),
        startIcon = Icons.Outlined.License,
        onClick = onClick
    )
}