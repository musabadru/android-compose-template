
package com.t8rin.imagetoolbox.core.di

import android.content.Context
import dagger.hilt.android.EntryPointAccessors

inline fun <reified T> Context.entryPoint(
    action: T.() -> Unit = {}
) = action(
    EntryPointAccessors.fromApplication(
        context = this,
        entryPoint = T::class.java
    )
)