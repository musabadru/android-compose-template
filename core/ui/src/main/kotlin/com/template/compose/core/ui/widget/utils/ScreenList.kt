package com.template.compose.core.ui.widget.utils

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.template.compose.core.domain.model.ExtraDataType
import com.template.compose.core.ui.utils.navigation.Screen

/**
 * Maps a set of incoming URIs/[extraDataType] to the tool [Screen]s that can
 * handle them, split into (visible, hidden-for-share). This template ships
 * with no tool screens registered, so it always returns an empty pair — add
 * candidate `Screen` entries here as you register new feature modules.
 */
@Composable
internal fun List<Uri>.screenList(
    extraDataType: ExtraDataType?
): State<Pair<List<Screen>, List<Screen>>> {
    return remember(this, extraDataType) {
        mutableStateOf(emptyList<Screen>() to emptyList())
    }
}
