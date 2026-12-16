package ssm.couchdb.dsl.model

import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * Information about a couchdb database.
 * TODO Use SHOUlD NOT BE H2 BU H3
 * @d2 query
 * @title Database
 * @parent [ssm.couchdb.dsl.CouchdbSsmD2Model]
 */
@JsExport
@JsName("DatabaseDTO")
interface DatabaseDTO {
    /**
     * Name of the database.
     * @example "komunease_ssm"
     */
    val name: DatabaseName
}
