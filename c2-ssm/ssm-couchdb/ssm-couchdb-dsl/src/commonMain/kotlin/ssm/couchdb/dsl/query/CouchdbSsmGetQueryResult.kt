package ssm.couchdb.dsl.query

import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable
import ssm.chaincode.dsl.model.Ssm
import ssm.chaincode.dsl.model.uri.SsmUri

@Serializable
@JsExport
@JsName("CouchdbSsmGetQueryResult")
// @JsExport: a data class would add copy and componentN to the JS surface.
@Suppress("UseDataClass")
class CouchdbSsmGetQueryResult(
    override val uri: SsmUri,
    override val item: Ssm?
) : CouchdbSsmGetQueryResultDTO
