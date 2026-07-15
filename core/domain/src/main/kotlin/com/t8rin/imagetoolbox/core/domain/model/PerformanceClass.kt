
package com.t8rin.imagetoolbox.core.domain.model

sealed interface PerformanceClass {
    data object Low : PerformanceClass
    data object Average : PerformanceClass
    data object High : PerformanceClass
}