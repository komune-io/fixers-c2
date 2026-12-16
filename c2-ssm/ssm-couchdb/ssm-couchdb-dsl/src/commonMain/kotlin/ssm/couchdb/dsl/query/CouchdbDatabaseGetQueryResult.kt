package ssm.couchdb.dsl.query

import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable
import ssm.couchdb.dsl.model.Database

@Serializable
@JsExport
@JsName("CouchdbDatabaseGetQueryResult")
// @JsExport: a data class would add copy and componentN to the JS surface.
@Suppress("UseDataClass")
class CouchdbDatabaseGetQueryResult(
    override val item: Database?,
) : CouchdbDatabaseGetQueryResultDTO
