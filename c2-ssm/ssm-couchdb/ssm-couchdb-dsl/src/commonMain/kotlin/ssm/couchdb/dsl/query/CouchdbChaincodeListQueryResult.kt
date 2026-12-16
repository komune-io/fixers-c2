package ssm.couchdb.dsl.query

import io.komune.c2.chaincode.dsl.ChaincodeUri
import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable

@Serializable
@JsExport
@JsName("CouchdbChaincodeListQueryResult")
// @JsExport: a data class would add copy and componentN to the JS surface.
@Suppress("UseDataClass")
class CouchdbChaincodeListQueryResult(
    override val items: List<ChaincodeUri>,
) : CouchdbChaincodeListQueryResultDTO
