package ssm.couchdb.dsl.model

import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable
import ssm.chaincode.dsl.model.ChaincodeId

@Serializable
@JsExport
@JsName("ChaincodeLscc")
// _id and _rev are the CouchDB field names; @JsExport: a data class would add copy and componentN to JS.
@Suppress("ConstructorParameterNaming", "UseDataClass")
class ChaincodeLscc(
    val _id: ChaincodeId,
    val _rev: String,
)
