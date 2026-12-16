package ssm.data.dsl.features.query

import io.komune.c2.chaincode.dsl.ChaincodeUri
import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable

/**
 * @d2 event
 * @parent [DataChaincodeListQueryFunction]
 * @title List SSMs: Result
 */
@Serializable
@JsExport
@JsName("DataChaincodeListQueryResult")
// @JsExport: a data class would add copy and componentN to the JS surface.
@Suppress("UseDataClass")
class DataChaincodeListQueryResult(
    override val items: List<ChaincodeUri>,
) : DataChaincodeListQueryResultDTO
