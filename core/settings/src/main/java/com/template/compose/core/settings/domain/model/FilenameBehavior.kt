
package com.template.compose.core.settings.domain.model

import com.template.compose.core.domain.model.HashingType

sealed interface FilenameBehavior {
    class None : FilenameBehavior

    class Overwrite : FilenameBehavior

    class Random : FilenameBehavior

    data class Checksum(
        val hashingType: HashingType
    ) : FilenameBehavior
}