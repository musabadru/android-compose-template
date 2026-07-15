package com.t8rin.imagetoolbox.core.ui.widget.preferences

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.t8rin.imagetoolbox.core.ui.utils.navigation.Screen

@Composable
internal fun ScreenPreference(
    screen: Screen,
    navigate: (Screen) -> Unit
) {
    PreferenceItem(
        onClick = { navigate(screen) },
        startIcon = screen.icon,
        title = stringResource(screen.title),
        subtitle = stringResource(screen.subtitle),
        modifier = Modifier.fillMaxWidth()
    )
}
