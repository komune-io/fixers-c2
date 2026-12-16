package ssm.couchdb.dsl.query

import f2.dsl.cqrs.page.OffsetPaginationDTO
import f2.dsl.cqrs.page.PageQueryResultDTO
import kotlin.js.JsExport
import kotlin.js.JsName
import ssm.chaincode.dsl.model.SsmDTO

/**
 * @d2 event
 * @parent [CouchdbSsmListQueryFunction]
 * @order 30
 * @title Result
 */
@JsExport
@JsName("CouchdbSsmListQueryResultDTO")
interface CouchdbSsmListQueryResultDTO: PageQueryResultDTO<SsmDTO> {
    override val pagination: OffsetPaginationDTO?
    override val items: List<SsmDTO>
    override val total: Int
}
