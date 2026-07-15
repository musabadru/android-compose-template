
package com.t8rin.snowfall

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.unit.IntSize
import androidx.lifecycle.Lifecycle
import com.t8rin.snowfall.Constants.defaultAlpha
import com.t8rin.snowfall.Constants.snowflakeDensity
import com.t8rin.snowfall.types.AnimType
import com.t8rin.snowfall.types.FlakeType
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlin.time.Duration.Companion.nanoseconds

/**
 * Creates flakes falling animation base on `FlakeType` param.
 * @param type type of flake.
 * @param colors list of Colors for Flakes
 * @param density density of Flakes must be between 0.0 (no Flakes) or 1.0 (a lot of Flakes). Default is 0.05
 * @param alpha transparency of the falling flakes
 *
 */
fun Modifier.snowfall(
    type: FlakeType,
    colors: List<Color>,
    density: Double = snowflakeDensity,
    alpha: Float = defaultAlpha,
): Modifier =
    letItSnow(
        flakeType = type,
        animType = AnimType.Falling, colors = colors,
        density = density,
        alpha = alpha
    )

/**
 * Creates flakes falling animation base on `FlakeType` param.
 * @param type type of flake.
 * @param color single Color for Flakes
 * @param density density of Flakes must be between 0.0 (no Flakes) or 1.0 (a lot of Flakes). Default is 0.05
 * @param alpha transparency of the falling flakes
 *
 */
fun Modifier.snowfall(
    type: FlakeType,
    color: Color = Color.Unspecified,
    density: Double = snowflakeDensity,
    alpha: Float = defaultAlpha,
): Modifier =
    letItSnow(
        flakeType = type,
        animType = AnimType.Falling, colors = listOf(color),
        density = density,
        alpha = alpha
    )

/**
 * Creates flakes melting animation base on `FlakeType` param.
 * @param type - type of flake.
 * @param colors - list of Colors for Flakes
 * @param density - density of Flakes must be between 0.0 (no Flakes) or 1.0 (a lot of Flakes). Default is 0.05
 *
 */
fun Modifier.snowmelt(
    type: FlakeType,
    colors: List<Color>,
    density: Double = snowflakeDensity,
): Modifier =
    letItSnow(type, AnimType.Melting, colors = colors, density = density)

/**
 * Creates flakes melting animation base on `FlakeType` param.
 * @param type - type of flake.
 * @param color - single Color for Flakes
 * @param density - density of Flakes must be between 0.0 (no Flakes) or 1.0 (a lot of Flakes). Default is 0.05
 *
 */
fun Modifier.snowmelt(
    type: FlakeType,
    color: Color = Color.Unspecified,
    density: Double = snowflakeDensity,
): Modifier =
    letItSnow(type, AnimType.Melting, colors = listOf(color), density = density)


private fun Modifier.letItSnow(
    flakeType: FlakeType,
    animType: AnimType,
    colors: List<Color>,
    density: Double,
    alpha: Float = 1f,
) = composed {
    val flakes = when (flakeType) {
        is FlakeType.Custom -> flakeType.data
    }
    var snowAnimState by remember {
        mutableStateOf(
            SnowAnimState(
                tick = -1,
                canvasSize = IntSize(0, 0),
                painters = flakes,
                animType = animType,
                colors = colors,
                density = density,
                alpha = alpha,
            )
        )
    }
    val lifecycleOwner = androidx.lifecycle.compose.LocalLifecycleOwner.current

    LaunchedEffect(Unit) {
        while (isActive) {
            if (lifecycleOwner.lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED)) {
                withFrameNanos { frameTimeNanos ->
                    val elapsedMillis =
                        (frameTimeNanos - snowAnimState.tickNanos).nanoseconds.inWholeMilliseconds
                    val isFirstRun = snowAnimState.tickNanos < 0
                    snowAnimState.tickNanos = frameTimeNanos
                    if (isFirstRun) return@withFrameNanos 0
                    snowAnimState.snowflakes.forEach {
                        it.update(elapsedMillis)
                    }
                    return@withFrameNanos frameTimeNanos
                }
            } else {
                withFrameNanos { frameTimeNanos ->
                    snowAnimState.tickNanos = frameTimeNanos
                }
            }
            delay(8L)
        }
    }
    onSizeChanged { newSize ->
        snowAnimState = snowAnimState.resize(newSize)
    }
        .clipToBounds()
        .drawWithContent {
            drawContent()
            snowAnimState.draw(this)
        }
}