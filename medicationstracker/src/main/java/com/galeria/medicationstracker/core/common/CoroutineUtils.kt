package com.galeria.medicationstracker.core.common

import kotlin.coroutines.cancellation.CancellationException

/**
 * Executes [block] and wraps the result in [Result], rethrowing [CancellationException]
 * to preserve structured concurrency and letting fatal JVM [Error]s propagate.
 */
inline fun <T> runCatchingCancellable(block: () -> T): Result<T> =
    try {
        Result.success(block())
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Result.failure(e)
    }