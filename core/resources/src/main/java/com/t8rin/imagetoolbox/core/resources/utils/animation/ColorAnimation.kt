
package com.t8rin.imagetoolbox.core.resources.utils.animation

import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.AnimationVector4D
import androidx.compose.animation.core.TwoWayConverter
import androidx.compose.animation.core.animateValueAsState
import androidx.compose.animation.core.spring
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.graphics.Color
import com.t8rin.imagetoolbox.core.resources.utils.toSafeSrgb

@Composable
fun animateColorAsState(
    targetValue: Color,
    animationSpec: AnimationSpec<Color> = spring(),
    label: String = "ColorAnimation",
    finishedListener: ((Color) -> Unit)? = null
): State<Color> = animateValueAsState(
    targetValue = targetValue,
    typeConverter = SafeColorVectorConverter,
    animationSpec = animationSpec,
    label = label,
    finishedListener = finishedListener
)

private val SafeColorVectorConverter = TwoWayConverter<Color, AnimationVector4D>(
    convertToVector = { color ->
        color.toSafeSrgb().run {
            AnimationVector4D(
                v1 = red,
                v2 = green,
                v3 = blue,
                v4 = alpha
            )
        }
    },
    convertFromVector = {
        Color(
            red = it.v1.toColorComponent(),
            green = it.v2.toColorComponent(),
            blue = it.v3.toColorComponent(),
            alpha = it.v4.toColorComponent()
        )
    }
)

private fun Float.toColorComponent(): Float = if (isFinite()) coerceIn(0f, 1f) else 0f