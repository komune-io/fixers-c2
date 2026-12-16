package ssm.data.dsl.features.query

import f2.dsl.fnc.F2Function
import io.komune.c2.chaincode.dsl.TransactionId
import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable
import ssm.chaincode.dsl.model.SessionName
import ssm.chaincode.dsl.model.uri.SsmUri

/**
 * Retrieve the state of a session corresponding to a given transaction within the blockchain.
 * @d2 function
 * @parent [ssm.data.dsl.model.DataSsmSession]
 * @order 30
 * @title Get Session Log
 */
typealias DataSsmSessionLogGetQueryFunction
        = F2Function<DataSsmSessionLogGetQueryDTO, DataSsmSessionLogGetQueryResultDTO>

/**
 * @d2 query
 * @parent [DataSsmSessionLogGetQueryFunction]
 * @title Get Session Log: Parameters
 */
@Serializable
@JsExport
@JsName("DataSsmSessionLogGetQuery")
// @JsExport: a data class would add copy and componentN to the JS surface.
@Suppress("UseDataClass")
class DataSsmSessionLogGetQuery(
    override val sessionName: SessionName,
    override val txId: TransactionId,
    override val ssmUri: SsmUri,
) : DataSsmSessionLogGetQueryDTO
