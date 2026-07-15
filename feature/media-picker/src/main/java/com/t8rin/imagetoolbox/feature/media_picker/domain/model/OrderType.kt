
package com.t8rin.imagetoolbox.feature.media_picker.domain.model

sealed class OrderType {
    data object Ascending : OrderType()
    data object Descending : OrderType()
}
