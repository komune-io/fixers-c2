package ssm.chaincode.dsl.query

import io.komune.c2.chaincode.dsl.Transaction
import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable
import ssm.chaincode.dsl.SsmItemResultDTO

/**
 * @d2 event
 * @parent [SsmGetTransactionQueryFunction]
 * @title Get a transaction: Result
 */
@Serializable
@JsExport
@JsName("SsmGetTransactionQueryResult")
class SsmGetTransactionQueryResult(
    override val item: Transaction?,
) : SsmItemResultDTO<Transaction>
