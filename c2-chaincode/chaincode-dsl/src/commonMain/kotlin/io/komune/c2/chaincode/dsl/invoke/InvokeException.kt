package io.komune.c2.chaincode.dsl.invoke

import kotlin.coroutines.ExperimentalStdlibCoroutineSupportApi
import kotlin.coroutines.debug.StackTraceRecoverable

// The non-null `message` field keeps the coroutine stack trace recovery from copying it through a
// constructor, so the copy is explicit, with the original as its cause.
@OptIn(ExperimentalStdlibCoroutineSupportApi::class)
class InvokeException(
    override val message: String,
    cause: Throwable? = null
) : Exception(message, cause), StackTraceRecoverable<InvokeException> {

    override fun copyForStackTraceRecovery(): InvokeException = InvokeException(message, this)

    companion object {
        fun List<String>.asInvokeException(): InvokeException = InvokeException(this.joinToString(";"))
    }
}
