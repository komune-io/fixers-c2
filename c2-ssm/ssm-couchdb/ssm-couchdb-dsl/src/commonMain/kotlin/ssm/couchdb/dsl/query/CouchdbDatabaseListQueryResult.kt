package ssm.couchdb.dsl.query

import f2.dsl.cqrs.page.OffsetPaginationDTO
import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable
import ssm.couchdb.dsl.model.DatabaseDTO

@Serializable
@JsExport
@JsName("CouchdbDatabaseListQueryResult")
// @JsExport: a data class would add copy and componentN to the JS surface.
@Suppress("UseDataClass")
class CouchdbDatabaseListQueryResult(
    override val pagination: OffsetPaginationDTO?,
    override val items: List<DatabaseDTO>,
    override val total: Int,
) : CouchdbDatabaseListQueryResultDTO
