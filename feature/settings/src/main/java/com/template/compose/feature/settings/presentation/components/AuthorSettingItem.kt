package com.template.compose.feature.settings.presentation.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import com.template.compose.core.resources.Icons
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.template.compose.core.resources.R
import com.template.compose.core.resources.icons.Forum
import com.template.compose.core.resources.shapes.MaterialStarShape
import com.template.compose.core.ui.widget.image.Picture
import com.template.compose.core.ui.widget.modifier.ShapeDefaults
import com.template.compose.core.ui.widget.modifier.container
import com.template.compose.core.ui.widget.preferences.PreferenceRow
import com.template.compose.feature.settings.presentation.components.additional.AuthorLinksSheet

@Composable
fun AuthorSettingItem(
    shape: Shape = ShapeDefaults.top
) {
    var showAuthorSheet by rememberSaveable { mutableStateOf(false) }

    PreferenceRow(
        modifier = Modifier.padding(horizontal = 8.dp),
        color = MaterialTheme.colorScheme.secondaryContainer,
        title = stringResource(R.string.app_developer),
        subtitle = stringResource(R.string.app_developer_nick),
        shape = shape,
        startIcon = Icons.Outlined.Forum,
        endContent = {
            Picture(
                model = painterResource(id = R.drawable.avatar),
                modifier = Modifier
                    .padding(end = 8.dp)
                    .size(64.dp)
                    .container(
                        shape = MaterialStarShape,
                        resultPadding = 0.dp
                    ),
                contentDescription = null
            )
        },
        onClick = { showAuthorSheet = true }
    )
    AuthorLinksSheet(
        visible = showAuthorSheet,
        onDismiss = { showAuthorSheet = false }
    )
}