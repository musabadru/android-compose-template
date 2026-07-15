
package com.t8rin.imagetoolbox.core.ui.utils.helper.image_vector

import androidx.compose.ui.graphics.drawscope.DrawScope

internal sealed class VNode {
    /**
     * Callback invoked whenever the node in the vector tree is modified in a way that would
     * change the output of the Vector
     */
    internal open var invalidateListener: ((VNode) -> Unit)? = null

    fun invalidate() {
        invalidateListener?.invoke(this)
    }

    abstract fun DrawScope.draw()
}