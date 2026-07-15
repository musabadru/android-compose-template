/*
 * ImageToolbox is an image editor for android
 * Copyright (c) 2026 T8RIN (Malik Mukhametzyanov)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 * You should have received a copy of the Apache License
 * along with this program.  If not, see <http://www.apache.org/licenses/LICENSE-2.0>.
 */

package com.t8rin.imagetoolbox.core.ui.widget.utils

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.t8rin.imagetoolbox.core.domain.model.ExtraDataType
import com.t8rin.imagetoolbox.core.ui.utils.navigation.Screen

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
