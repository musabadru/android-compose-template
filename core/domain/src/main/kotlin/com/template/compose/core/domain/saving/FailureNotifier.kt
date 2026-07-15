
package com.template.compose.core.domain.saving

fun interface FailureNotifier {
    fun send(error: Throwable)
}