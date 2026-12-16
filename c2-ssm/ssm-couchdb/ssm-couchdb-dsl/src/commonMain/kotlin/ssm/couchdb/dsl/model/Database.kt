package ssm.couchdb.dsl.model

import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable

typealias DatabaseName = String

@Serializable
@JsExport
@JsName("Database")
// @JsExport: a data class would add copy and componentN to the JS surface.
@Suppress("UseDataClass")
class Database(
    override val name: DatabaseName,
) : DatabaseDTO
