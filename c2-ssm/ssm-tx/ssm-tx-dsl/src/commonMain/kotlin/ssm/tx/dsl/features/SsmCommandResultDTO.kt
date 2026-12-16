package ssm.tx.dsl.features

import f2.dsl.cqrs.Event
import io.komune.c2.chaincode.dsl.TransactionId
import kotlin.js.JsExport
import kotlin.js.JsName

@JsExport
@JsName("SsmCommandResultDTO")
interface SsmCommandResultDTO : Event {
    /**
     * Identifier of the transaction.
     * @example [ssm.chaincode.dsl.blockchain.Transaction.transactionId]
     */
    val transactionId: TransactionId
}
