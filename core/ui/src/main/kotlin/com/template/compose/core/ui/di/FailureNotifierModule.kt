
package com.template.compose.core.ui.di

import com.template.compose.core.domain.saving.FailureNotifier
import com.template.compose.core.ui.utils.helper.AppToastHost
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object FailureNotifierModule {

    @Provides
    @Singleton
    fun notifier(): FailureNotifier = FailureNotifier(AppToastHost::showFailureToast)

}