
package com.template.compose.feature.settings.presentation.components

import androidx.compose.foundation.layout.padding
import com.template.compose.core.resources.Icons
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.template.compose.core.domain.ISSUE_TRACKER
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.BugReport
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import com.template.compose.core.ui.widget.preferences.PreferenceItem

@Composable
fun IssueTrackerSettingItem(
    shape: Shape = ShapeDefaults.center,
    modifier: Modifier = Modifier.padding(horizontal = 8.dp)
) {
    val linkHandler = LocalUriHandler.current
    PreferenceItem(
        shape = shape,
        modifier = modifier,
        title = stringResource(R.string.issue_tracker),
        subtitle = stringResource(R.string.issue_tracker_sub),
        startIcon = Icons.Outlined.BugReport,
        onClick = {
            linkHandler.openUri(ISSUE_TRACKER)
        }
    )
}