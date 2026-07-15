
package com.template.compose.feature.settings.presentation.components

import androidx.compose.foundation.layout.padding
import com.template.compose.core.resources.Icons
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.template.compose.core.domain.TELEGRAM_CHANNEL_LINK
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.RssFeed
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import com.template.compose.core.ui.widget.preferences.PreferenceRow

@Composable
fun TelegramChannelSettingItem(
    shape: Shape = ShapeDefaults.center,
    modifier: Modifier = Modifier.padding(horizontal = 8.dp)
) {
    val linkHandler = LocalUriHandler.current
    PreferenceRow(
        shape = shape,
        onClick = {
            linkHandler.openUri(TELEGRAM_CHANNEL_LINK)
        },
        startIcon = Icons.Rounded.RssFeed,
        title = stringResource(R.string.ci_channel),
        subtitle = stringResource(R.string.ci_channel_sub),
        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        modifier = modifier
    )
}