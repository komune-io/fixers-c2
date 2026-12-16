package ssm.couchdb.dsl.query

import f2.dsl.cqrs.Event
import kotlin.js.JsExport
import kotlin.js.JsName
import ssm.chaincode.dsl.model.SsmSessionStateDTO

@JsExport
@JsName("CouchdbSsmSessionStateGetQueryResultDTO")
interface CouchdbSsmSessionStateGetQueryResultDTO : Event {
    /**
     * Retrieved sessions.
     */
    val item: SsmSessionStateDTO
}
