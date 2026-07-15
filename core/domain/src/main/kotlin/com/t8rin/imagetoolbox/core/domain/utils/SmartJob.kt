
package com.t8rin.imagetoolbox.core.domain.utils

import kotlinx.coroutines.Job
import kotlinx.coroutines.cancelChildren

/**
 * [Job] delegate which automatically cancels previous instance after setting new value,
 * @param onCancelled called when previous job is about to cancel
 **/
private class SmartJobImpl(
    private val onCancelled: (Job) -> Unit = {}
) : ReadWriteDelegate<Job?> {

    private var job: Job? = null

    override fun get(): Job? = job

    override fun set(value: Job?) {
        job?.apply {
            onCancelled(this)
            cancelChildren()
            cancel()
        }
        job = value
    }
}

/**
 * [Job] delegate which automatically cancels previous instance after setting new value,
 * @param onCancelled called when previous job is about to cancel
 **/
fun smartJob(
    onCancelled: (Job) -> Unit = {}
): ReadWriteDelegate<Job?> = SmartJobImpl(onCancelled)