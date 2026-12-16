package ssm.sdk.core.ktor

internal data class OutcomeWire(
    val transactionId: String? = null,
    val blockNumber: Long? = null,
    val payload: String? = null,
    val errorCode: String? = null,
    val errorMessage: String? = null,
)
