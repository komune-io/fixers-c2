package ssm.couchdb.dsl.query

import f2.dsl.cqrs.Event
import kotlin.js.JsExport
import kotlin.js.JsName
import ssm.couchdb.dsl.model.ChangeEventId
import ssm.couchdb.dsl.model.DatabaseChangesDTO

/**
 * @d2 model
 * @title Get Database: Result
 * @parent [CouchdbDatabaseGetQueryFunction]
 */
@JsExport
@JsName("CouchdbDatabaseGetChangesQueryResultDTO")
interface CouchdbDatabaseGetChangesQueryResultDTO : Event {
    /**
     * The name of the database.
     */
    val items: List<DatabaseChangesDTO>
    val lastEventId: ChangeEventId?
}
