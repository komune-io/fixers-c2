package ssm.data.dsl.features.query

import io.komune.c2.chaincode.dsl.TransactionId
import kotlin.js.JsExport
import kotlin.js.JsName
import ssm.chaincode.dsl.model.SessionName
import ssm.chaincode.dsl.model.uri.SsmUriDTO

@JsExport
@JsName("DataSsmSessionLogGetQueryDTO")
interface DataSsmSessionLogGetQueryDTO : DataQueryDTO {
    /**
     * Identifier of the session to retrieve.
     * @example [ssm.data.dsl.model.DataSsmSession.sessionName]
     */
    val sessionName: SessionName

    /**
     * Identifier of the transaction to retrieve.
     * @example [ssm.chaincode.dsl.blockchain.Transaction.transactionId]
     */
    val txId: TransactionId
    override val ssmUri: SsmUriDTO
}
