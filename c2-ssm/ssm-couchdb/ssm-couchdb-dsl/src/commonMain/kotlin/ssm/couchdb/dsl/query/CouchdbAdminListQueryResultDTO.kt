package ssm.couchdb.dsl.query

import f2.dsl.cqrs.Event
import kotlin.js.JsExport
import kotlin.js.JsName
import ssm.chaincode.dsl.model.AgentDTO

/**
 * @d2 model
 * @title Get all admins: Result
 * @parent [CouchdbAdminListQueryFunction]
 */
@JsExport
@JsName("CouchdbAdminListQueryResultDTO")
interface CouchdbAdminListQueryResultDTO : Event {
    /**
     * Names of the admin.
     */
    val items: List<AgentDTO>
}
