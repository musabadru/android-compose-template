
package com.template.compose.core.data.di

import com.template.compose.core.data.coroutines.AndroidDispatchersHolder
import com.template.compose.core.data.coroutines.AppScopeImpl
import com.template.compose.core.data.utils.executorDispatcher
import com.template.compose.core.di.DecodingDispatcher
import com.template.compose.core.di.DefaultDispatcher
import com.template.compose.core.di.EncodingDispatcher
import com.template.compose.core.di.IoDispatcher
import com.template.compose.core.di.UiDispatcher
import com.template.compose.core.domain.coroutines.AppScope
import com.template.compose.core.domain.coroutines.DispatchersHolder
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.Dispatchers
import java.util.concurrent.Executors
import javax.inject.Singleton
import kotlin.coroutines.CoroutineContext


@Module
@InstallIn(SingletonComponent::class)
internal interface CoroutinesModule {

    @Binds
    @Singleton
    fun dispatchersHolder(
        dispatchers: AndroidDispatchersHolder
    ): DispatchersHolder

    @Binds
    @Singleton
    fun appScope(
        impl: AppScopeImpl
    ): AppScope

    companion object {

        @DefaultDispatcher
        @Singleton
        @Provides
        fun defaultDispatcher(): CoroutineContext = executorDispatcher {
            Executors.newCachedThreadPool()
        }

        @DecodingDispatcher
        @Singleton
        @Provides
        fun decodingDispatcher(): CoroutineContext = executorDispatcher {
            Executors.newFixedThreadPool(
                2 * Runtime.getRuntime().availableProcessors() + 1
            )
        }

        @EncodingDispatcher
        @Singleton
        @Provides
        fun encodingDispatcher(): CoroutineContext = executorDispatcher {
            Executors.newSingleThreadExecutor()
        }

        @IoDispatcher
        @Singleton
        @Provides
        fun ioDispatcher(): CoroutineContext = Dispatchers.IO

        @UiDispatcher
        @Singleton
        @Provides
        fun uiDispatcher(): CoroutineContext = Dispatchers.Main.immediate

    }

}