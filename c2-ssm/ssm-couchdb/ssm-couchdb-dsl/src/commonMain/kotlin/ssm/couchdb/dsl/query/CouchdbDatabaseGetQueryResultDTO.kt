package ssm.couchdb.dsl.query

import f2.dsl.cqrs.Event
import kotlin.js.JsExport
import kotlin.js.JsName
import ssm.couchdb.dsl.model.Database
import ssm.couchdb.dsl.model.DatabaseDTO

/**
 * @d2 model
 * @title Get Database: Result
 * @parent [CouchdbDatabaseGetQueryFunction]
 */
@JsExport
@JsName("CouchdbDatabaseGetQueryResultDTO")
interface CouchdbDatabaseGetQueryResultDTO : Event {
    /**
     * The name of the database.
     */
    val item: DatabaseDTO?
}
