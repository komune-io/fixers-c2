package ssm.couchdb.dsl.query

import kotlin.js.JsExport
import kotlin.js.JsName
import ssm.couchdb.dsl.model.ChangeEventId
import ssm.couchdb.dsl.model.DatabaseChanges

@JsExport
@JsName("CouchdbDatabaseGetChangesQueryResult")
// @JsExport: a data class would add copy and componentN to the JS surface.
@Suppress("UseDataClass")
class CouchdbDatabaseGetChangesQueryResult(
    override val items: List<DatabaseChanges>,
    override val lastEventId: ChangeEventId?,
) : CouchdbDatabaseGetChangesQueryResultDTO
