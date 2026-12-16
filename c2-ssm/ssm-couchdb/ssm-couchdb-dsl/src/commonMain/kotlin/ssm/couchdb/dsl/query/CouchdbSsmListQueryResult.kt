package ssm.couchdb.dsl.query

import f2.dsl.cqrs.page.OffsetPaginationDTO
import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable
import ssm.chaincode.dsl.model.Ssm

@Serializable
@JsExport
@JsName("CouchdbSsmListQueryResult")
// @JsExport: a data class would add copy and componentN to the JS surface.
@Suppress("UseDataClass")
class CouchdbSsmListQueryResult(
    override val pagination: OffsetPaginationDTO?,
    override val items: List<Ssm>,
    override val total: Int,
) : CouchdbSsmListQueryResultDTO
