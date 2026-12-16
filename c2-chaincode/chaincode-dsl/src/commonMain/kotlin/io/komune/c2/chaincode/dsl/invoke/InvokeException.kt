package io.komune.c2.chaincode.dsl.invoke

// The coroutine stack trace recovery cannot copy it (the `message` field), and the fix,
// `kotlin.coroutines.debug.StackTraceRecoverable`, is a JVM-only experimental stdlib API this
// common class cannot implement.
@Suppress("MissingStackTraceRecoverable")
class InvokeException(
    override val message: String,
    cause: Throwable? = null
) : Exception(message, cause) {

    companion object {
        fun List<String>.asInvokeException(): InvokeException = InvokeException(this.joinToString(";"))
    }
}

