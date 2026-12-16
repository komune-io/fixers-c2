package ssm.data.dsl.model

import io.komune.c2.chaincode.dsl.Transaction
import io.komune.c2.chaincode.dsl.TransactionDTO
import kotlin.js.JsExport
import kotlin.js.JsName
import ssm.chaincode.dsl.model.SsmSessionStateDTO

@JsExport
@JsName("DataSsmSessionStateDTO")
interface DataSsmSessionStateDTO {
    /**
     * The state of an SSM session.
     */
    val details: SsmSessionStateDTO

    /**
     * Transaction that initiated the state of the session.
     */
    val transaction: TransactionDTO?
}
