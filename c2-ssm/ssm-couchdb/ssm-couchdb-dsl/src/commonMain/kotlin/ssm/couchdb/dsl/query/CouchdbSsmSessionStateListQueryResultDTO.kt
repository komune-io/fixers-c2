package ssm.couchdb.dsl.query

import f2.dsl.cqrs.page.OffsetPaginationDTO
import f2.dsl.cqrs.page.PageQueryResultDTO
import kotlin.js.JsExport
import kotlin.js.JsName
import ssm.chaincode.dsl.model.SsmSessionStateDTO

@JsExport
@JsName("CouchdbSsmSessionStateListQueryResultDTO")
interface CouchdbSsmSessionStateListQueryResultDTO : PageQueryResultDTO<SsmSessionStateDTO> {
    /**
     * Retrieved sessions.
     */
    override val pagination: OffsetPaginationDTO?
    /**
     * Retrieved sessions.
     */
    override val items: List<SsmSessionStateDTO>
}
