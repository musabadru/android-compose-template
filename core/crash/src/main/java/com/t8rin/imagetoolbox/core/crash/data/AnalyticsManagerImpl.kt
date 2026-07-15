
package com.t8rin.imagetoolbox.core.crash.data

import com.t8rin.imagetoolbox.core.domain.remote.AnalyticsManager

internal object AnalyticsManagerImpl : AnalyticsManager {

    override var allowCollectCrashlytics: Boolean = false

    override var allowCollectAnalytics: Boolean = false

    override fun updateAnalyticsCollectionEnabled(value: Boolean) = Unit

    override fun updateAllowCollectCrashlytics(value: Boolean) = Unit

    override fun sendReport(throwable: Throwable) = Unit

    override fun registerScreenOpen(screenName: String) = Unit

    override fun pushMetric(
        tag: String,
        metric: String
    ) = Unit

}