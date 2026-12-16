package ssm.couchdb.dsl.model

import kotlin.js.JsExport
import kotlin.js.JsName

typealias ChangeEventId = String

@JsExport
@JsName("DatabaseChanges")
// @JsExport: a data class would add copy and componentN to the JS surface.
@Suppress("UseDataClass")
class DatabaseChanges(
    override val changeEventId: ChangeEventId,
    override val docType: DocType<Any>?,
    override val objectId: String
) : DatabaseChangesDTO
