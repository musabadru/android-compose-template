
package com.template.compose.feature.settings.presentation.components

import androidx.compose.foundation.layout.padding
import com.template.compose.core.resources.Icons
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.SyncArrowDown
import com.template.compose.core.ui.theme.mixedContainer
import com.template.compose.core.ui.theme.onMixedContainer
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import com.template.compose.core.ui.widget.preferences.PreferenceItem

@Composable
fun CheckUpdatesButtonSettingItem(
    onClick: () -> Unit,
    shape: Shape = ShapeDefaults.bottom,
    modifier: Modifier = Modifier.padding(horizontal = 8.dp)
) {
    PreferenceItem(
        title = stringResource(R.string.check_for_updates),
        containerColor = MaterialTheme.colorScheme.mixedContainer,
        contentColor = MaterialTheme.colorScheme.onMixedContainer,
        modifier = modifier,
        shape = shape,
        startIcon = Icons.Outlined.SyncArrowDown,
        overrideIconShapeContentColor = true,
        onClick = onClick
    )
}