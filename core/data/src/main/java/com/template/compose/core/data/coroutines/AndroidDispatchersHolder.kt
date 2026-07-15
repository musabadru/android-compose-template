
package com.template.compose.core.data.coroutines

import com.template.compose.core.di.DecodingDispatcher
import com.template.compose.core.di.DefaultDispatcher
import com.template.compose.core.di.EncodingDispatcher
import com.template.compose.core.di.IoDispatcher
import com.template.compose.core.di.UiDispatcher
import com.template.compose.core.domain.coroutines.DispatchersHolder
import javax.inject.Inject
import kotlin.coroutines.CoroutineContext

internal data class AndroidDispatchersHolder @Inject constructor(
    @UiDispatcher override val uiDispatcher: CoroutineContext,
    @IoDispatcher override val ioDispatcher: CoroutineContext,
    @EncodingDispatcher override val encodingDispatcher: CoroutineContext,
    @DecodingDispatcher override val decodingDispatcher: CoroutineContext,
    @DefaultDispatcher override val defaultDispatcher: CoroutineContext
) : DispatchersHolder