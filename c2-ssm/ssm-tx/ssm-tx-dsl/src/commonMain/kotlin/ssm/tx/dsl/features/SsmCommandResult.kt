package ssm.tx.dsl.features

import io.komune.c2.chaincode.dsl.TransactionId
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * Response of the API after a command has been executed.
 * @d2 model
 * @parent [ssm.chaincode.dsl.SsmChaincodeD2Model]
 * @title SSM-CHAINCODE/InvokeReturn
 */
@JsExport
@JsName("SsmCommandResult")
data class SsmCommandResult(
    /**
     * Identifier of the transaction.
     * @example [ssm.chaincode.dsl.blockchain.Transaction.transactionId]
     */
    override val transactionId: TransactionId,
): SsmCommandResultDTO
