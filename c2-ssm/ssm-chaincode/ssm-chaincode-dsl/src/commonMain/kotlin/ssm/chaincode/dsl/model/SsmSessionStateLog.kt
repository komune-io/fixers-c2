package ssm.chaincode.dsl.model

import io.komune.c2.chaincode.dsl.TransactionId
import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable

/**
 * Associates a session state with the actual blockchain transaction that lead to it.
 * @d2 model
 * @parent [SsmSession]
 * @order 20
 */
@Serializable
@JsExport
@JsName("SsmSessionStateLog")
data class SsmSessionStateLog(
    override val txId: TransactionId,
    override val state: SsmSessionState,
) : SsmSessionStateLogDTO
