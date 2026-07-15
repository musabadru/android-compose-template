
package com.t8rin.imagetoolbox.core.ui.widget.modifier

import androidx.compose.animation.core.AnimationState
import androidx.compose.animation.core.VectorConverter
import androidx.compose.animation.core.animateTo
import androidx.compose.animation.core.tween
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.drawscope.ContentDrawScope
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.node.DrawModifierNode
import androidx.compose.ui.node.ModifierNodeElement
import androidx.compose.ui.node.invalidateDraw
import androidx.compose.ui.platform.InspectorInfo
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

fun Modifier.pulsate(
    range: ClosedFloatingPointRange<Float> = 0.95f..1.05f,
    duration: Int = 1000,
    enabled: Boolean = true
): Modifier = this then PulsateElement(
    range = range,
    duration = duration,
    enabled = enabled
)

private data class PulsateElement(
    val range: ClosedFloatingPointRange<Float>,
    val duration: Int,
    val enabled: Boolean
) : ModifierNodeElement<PulsateNode>() {

    override fun create(): PulsateNode = PulsateNode(
        range = range,
        duration = duration,
        enabled = enabled
    )

    override fun update(node: PulsateNode) {
        node.update(
            range = range,
            duration = duration,
            enabled = enabled
        )
    }

    override fun InspectorInfo.inspectableProperties() {
        name = "pulsate"
        properties["range"] = range
        properties["duration"] = duration
        properties["enabled"] = enabled
    }
}

private class PulsateNode(
    private var range: ClosedFloatingPointRange<Float>,
    private var duration: Int,
    private var enabled: Boolean
) : Modifier.Node(), DrawModifierNode {

    private var scale = range.start
    private var job: Job? = null

    override fun onAttach() {
        start()
    }

    override fun onDetach() {
        job?.cancel()
        job = null
    }

    fun update(
        range: ClosedFloatingPointRange<Float>,
        duration: Int,
        enabled: Boolean
    ) {
        val changed = this.range != range ||
                this.duration != duration ||
                this.enabled != enabled

        this.range = range
        this.duration = duration
        this.enabled = enabled

        if (changed && isAttached) {
            start()
        }
    }

    private fun start() {
        job?.cancel()

        if (!enabled) {
            scale = 1f
            invalidateDraw()
            return
        }

        job = coroutineScope.launch {
            val animationState = AnimationState(
                typeConverter = Float.VectorConverter,
                initialValue = scale.coerceIn(range.start, range.endInclusive)
            )

            while (true) {
                animationState.animateTo(
                    targetValue = range.endInclusive,
                    animationSpec = tween(durationMillis = duration)
                ) {
                    scale = value
                    invalidateDraw()
                }

                animationState.animateTo(
                    targetValue = range.start,
                    animationSpec = tween(durationMillis = duration)
                ) {
                    scale = value
                    invalidateDraw()
                }
            }
        }
    }

    override fun ContentDrawScope.draw() {
        if (enabled) {
            val contentDrawScope = this

            withTransform(
                transformBlock = {
                    scale(
                        scaleX = scale,
                        scaleY = scale,
                        pivot = center
                    )
                }
            ) {
                contentDrawScope.drawContent()
            }
        } else {
            drawContent()
        }
    }
}