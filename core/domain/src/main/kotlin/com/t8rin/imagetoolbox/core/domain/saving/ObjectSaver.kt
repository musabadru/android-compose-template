
package com.t8rin.imagetoolbox.core.domain.saving

import kotlin.reflect.KClass

interface ObjectSaver {

    suspend fun <O : Any> saveObject(
        key: String,
        value: O,
    ): Boolean

    suspend fun <O : Any> restoreObject(
        key: String,
        kClass: KClass<O>,
    ): O?

}

suspend inline fun <reified O : Any> ObjectSaver.saveObject(value: O): Boolean = saveObject(
    key = O::class.simpleName.toString(),
    value = value
)

suspend inline fun <reified O : Any> ObjectSaver.restoreObject(): O? = restoreObject(
    key = O::class.simpleName.toString(),
    kClass = O::class
)