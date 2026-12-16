package ssm.couchdb.dsl.query

import f2.dsl.cqrs.page.OffsetPaginationDTO
import f2.dsl.cqrs.page.PageQueryResultDTO
import kotlin.js.JsExport
import kotlin.js.JsName
import ssm.couchdb.dsl.model.DatabaseDTO

/**
 * @d2 model
 * @title Results
 * @parent [CouchdbDatabaseListQueryFunction]
 */
@JsExport
@JsName("CouchdbDatabaseListQueryResultDTO")
interface CouchdbDatabaseListQueryResultDTO : PageQueryResultDTO<DatabaseDTO> {
    override val total: Int
    override val pagination: OffsetPaginationDTO?
    override val items: List<DatabaseDTO>
}
