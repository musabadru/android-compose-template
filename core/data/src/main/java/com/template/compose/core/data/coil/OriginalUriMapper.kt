
package com.template.compose.core.data.coil

import coil3.map.Mapper
import coil3.request.Options
import coil3.toUri
import com.template.compose.core.utils.UriReplacements

internal object OriginalUriMapper : Mapper<Any, Any> {
    override fun map(
        data: Any,
        options: Options
    ): Any? = when (data) {
        is String -> UriReplacements.resolve(data).takeIf { it != data }
        is android.net.Uri -> UriReplacements.resolve(data).takeIf { it != data }
        is coil3.Uri -> UriReplacements.resolve(data.toString())
            .takeIf { it != data.toString() }
            ?.toUri()

        else -> null
    }
}