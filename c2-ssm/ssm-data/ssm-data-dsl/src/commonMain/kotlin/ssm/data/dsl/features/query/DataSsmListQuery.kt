package ssm.data.dsl.features.query

import f2.dsl.fnc.F2Function
import io.komune.c2.chaincode.dsl.ChaincodeUri
import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable

/**
 * Retrieves all known SSMs.
 * @d2 function
 * @parent [ssm.data.dsl.DataSsmD2Query]
 * @order 20
 * @title List SSMs
 */
typealias DataSsmListQueryFunction = F2Function<DataSsmListQuery, DataSsmListQueryResult>

/**
 * @d2 query
 * @parent [DataSsmListQueryFunction]
 * @title List SSMs: Parameters
 */
@Serializable
@JsExport
@JsName("DataSsmListQuery")
// @JsExport: a data class would add copy and componentN to the JS surface.
@Suppress("UseDataClass")
class DataSsmListQuery(
    val chaincodes: List<ChaincodeUri>
) : DataSsmListQueryDTO
