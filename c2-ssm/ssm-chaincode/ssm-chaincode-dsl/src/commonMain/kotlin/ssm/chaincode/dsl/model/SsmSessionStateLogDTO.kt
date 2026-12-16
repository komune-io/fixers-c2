package ssm.chaincode.dsl.model

import io.komune.c2.chaincode.dsl.TransactionId
import kotlin.js.JsExport
import kotlin.js.JsName

@JsExport
@JsName("SsmSessionStateLogDTO")
interface SsmSessionStateLogDTO {
    /**
     * Id of the [Transaction][ssm.chaincode.dsl.blockchain.Transaction] the state is originated from.
     * @example [ssm.chaincode.dsl.blockchain.Transaction.transactionId]
     */
    val txId: TransactionId

    /**
     * The state generated with the transaction.
     */
    val state: SsmSessionStateDTO
}
