
package com.template.compose.core.domain.model

sealed interface PerformanceClass {
    data object Low : PerformanceClass
    data object Average : PerformanceClass
    data object High : PerformanceClass
}