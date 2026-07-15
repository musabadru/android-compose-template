
package com.t8rin.imagetoolbox.benchmark

import androidx.annotation.RequiresApi
import androidx.benchmark.macro.junit4.BaselineProfileRule
import org.junit.Rule
import org.junit.Test

@RequiresApi(28)
class BaselineProfileGenerator {
    @get:Rule
    val baselineProfileRule = BaselineProfileRule()

    @Test
    fun startup() = baselineProfileRule.collect(
        packageName = "com.template.compose",
        includeInStartupProfile = true,
        profileBlock = {
            startActivityAndWait()
            device.pressBack()
        }
    )
}