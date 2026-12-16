package ssm.couchdb.dsl.query

import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable
import ssm.chaincode.dsl.model.Agent

@Serializable
@JsExport
@JsName("CouchdbUserListQueryResult")
// @JsExport: a data class would add copy and componentN to the JS surface.
@Suppress("UseDataClass")
class CouchdbUserListQueryResult(
    override val items: List<Agent>,
) : CouchdbUserListQueryResultDTO
