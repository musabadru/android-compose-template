
package com.template.compose.feature.settings.presentation.components

import android.net.Uri
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.template.compose.core.resources.Icons
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.FolderShared
import com.template.compose.core.resources.icons.FolderSpecial
import com.template.compose.core.resources.utils.animation.animateColorAsState
import com.template.compose.core.settings.presentation.provider.LocalSettingsState
import com.template.compose.core.ui.theme.takeColorFromScheme
import com.template.compose.core.ui.utils.content_pickers.rememberFolderPicker
import com.template.compose.core.ui.utils.provider.SafeLocalContainerColor
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import com.template.compose.core.ui.widget.preferences.PreferenceItem
import com.template.compose.core.utils.uiPath

@Composable
fun SavingFolderSettingItemGroup(
    modifier: Modifier = Modifier,
    onValueChange: (Uri?) -> Unit
) {
    Column(modifier) {
        val settingsState = LocalSettingsState.current
        val currentFolderUri = settingsState.saveFolderUri
        val enabled = !settingsState.saveToOriginalFolder
        val launcher = rememberFolderPicker(
            onSuccess = onValueChange
        )

        PreferenceItem(
            shape = ShapeDefaults.top,
            onClick = { onValueChange(null) },
            title = stringResource(R.string.def),
            subtitle = stringResource(R.string.default_folder),
            enabled = enabled,
            containerColor = takeColorFromScheme {
                if (currentFolderUri == null) secondaryContainer.copy(0.7f)
                else SafeLocalContainerColor
            },
            startIcon = Icons.Outlined.FolderSpecial,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp)
                .border(
                    width = settingsState.borderWidth,
                    color = animateColorAsState(
                        if (currentFolderUri == null) {
                            MaterialTheme.colorScheme.onSecondaryContainer.copy(0.5f)
                        } else Color.Transparent
                    ).value,
                    shape = ShapeDefaults.top
                )
        )
        Spacer(modifier = Modifier.height(4.dp))
        PreferenceItem(
            shape = ShapeDefaults.bottom,
            onClick = {
                launcher.pickFolder(currentFolderUri)
            },
            title = stringResource(R.string.custom),
            subtitle = currentFolderUri.uiPath(
                default = stringResource(R.string.unspecified)
            ),
            enabled = enabled,
            containerColor = takeColorFromScheme {
                if (currentFolderUri != null) secondaryContainer.copy(0.7f)
                else Color.Unspecified
            },
            startIcon = Icons.Outlined.FolderShared,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp)
                .border(
                    width = settingsState.borderWidth,
                    color = animateColorAsState(
                        if (currentFolderUri != null) {
                            MaterialTheme.colorScheme.onSecondaryContainer.copy(0.5f)
                        } else Color.Transparent
                    ).value,
                    shape = ShapeDefaults.bottom
                )
        )
    }
}