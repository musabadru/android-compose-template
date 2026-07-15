
package com.t8rin.imagetoolbox.core.data.coroutines

import com.t8rin.imagetoolbox.core.di.DecodingDispatcher
import com.t8rin.imagetoolbox.core.di.DefaultDispatcher
import com.t8rin.imagetoolbox.core.di.EncodingDispatcher
import com.t8rin.imagetoolbox.core.di.IoDispatcher
import com.t8rin.imagetoolbox.core.di.UiDispatcher
import com.t8rin.imagetoolbox.core.domain.coroutines.DispatchersHolder
import javax.inject.Inject
import kotlin.coroutines.CoroutineContext

internal data class AndroidDispatchersHolder @Inject constructor(
    @UiDispatcher override val uiDispatcher: CoroutineContext,
    @IoDispatcher override val ioDispatcher: CoroutineContext,
    @EncodingDispatcher override val encodingDispatcher: CoroutineContext,
    @DecodingDispatcher override val decodingDispatcher: CoroutineContext,
    @DefaultDispatcher override val defaultDispatcher: CoroutineContext
) : DispatchersHolder