
package com.t8rin.imagetoolbox.core.domain.saving.model

sealed class SaveResult(
    open val savingPath: String
) {

    data class Success(
        val message: String? = null,
        override val savingPath: String,
        val isOverwritten: Boolean = false,
        val savedBytes: Long = 0,
    ) : SaveResult(savingPath)

    sealed class Error(open val throwable: Throwable) : SaveResult("") {
        data object MissingPermissions : Error(IllegalAccessException("MissingPermissions"))

        data class Exception(
            override val throwable: Throwable
        ) : Error(throwable)
    }

    data class Skipped(
        val uri: String? = null
    ) : SaveResult("")

    fun onSuccess(
        action: () -> Unit
    ): SaveResult = apply {
        if (this is Success) action()
    }
}

fun List<SaveResult>.onSuccess(
    action: () -> Unit
): List<SaveResult> = apply {
    if (this.any { it is SaveResult.Success }) action()
}