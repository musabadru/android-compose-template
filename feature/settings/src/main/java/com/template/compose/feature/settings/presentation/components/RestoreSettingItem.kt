
package com.template.compose.feature.settings.presentation.components

import android.net.Uri
import androidx.compose.foundation.layout.padding
import com.template.compose.core.resources.Icons
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.DownloadFile
import com.template.compose.core.ui.utils.content_pickers.rememberFilePicker
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import com.template.compose.core.ui.widget.preferences.PreferenceItem

@Composable
fun RestoreSettingItem(
    onObtainBackupFile: (uri: Uri) -> Unit,
    shape: Shape = ShapeDefaults.center,
    modifier: Modifier = Modifier.padding(horizontal = 8.dp)
) {
    val filePicker = rememberFilePicker(onSuccess = onObtainBackupFile)

    PreferenceItem(
        onClick = filePicker::pickFile,
        shape = shape,
        modifier = modifier,
        title = stringResource(R.string.restore),
        subtitle = stringResource(R.string.restore_sub),
        startIcon = Icons.Outlined.DownloadFile
    )
}