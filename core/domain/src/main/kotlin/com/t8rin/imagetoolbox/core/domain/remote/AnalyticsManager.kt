
package com.t8rin.imagetoolbox.core.domain.remote

interface AnalyticsManager {

    val allowCollectCrashlytics: Boolean

    val allowCollectAnalytics: Boolean

    fun updateAnalyticsCollectionEnabled(value: Boolean)

    fun updateAllowCollectCrashlytics(value: Boolean)

    fun sendReport(throwable: Throwable)

    fun registerScreenOpen(screenName: String)

    fun pushMetric(
        tag: String,
        metric: String
    )

}