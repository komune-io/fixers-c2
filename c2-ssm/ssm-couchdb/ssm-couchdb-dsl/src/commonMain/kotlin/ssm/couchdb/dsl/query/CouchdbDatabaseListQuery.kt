package ssm.couchdb.dsl.query

import f2.dsl.cqrs.page.OffsetPaginationDTO
import f2.dsl.fnc.F2Function
import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable
import ssm.chaincode.dsl.model.ChaincodeId
import ssm.chaincode.dsl.model.ChannelId

/**
 * @title Retrieves the list of databases.
 * @d2 query
 * @order 10
 * @parent [ssm.couchdb.dsl.CouchdbSsmD2Query]
 */
typealias CouchdbDatabaseListQueryFunction = F2Function<CouchdbDatabaseListQueryDTO, CouchdbDatabaseListQueryResultDTO>

@Serializable
@JsExport
@JsName("CouchdbDatabaseListQuery")
// @JsExport: a data class would add copy and componentN to the JS surface.
@Suppress("UseDataClass")
class CouchdbDatabaseListQuery(
    override val pagination: OffsetPaginationDTO? = null,
    override val channelId: ChannelId? = null,
    override val chaincodeId: ChaincodeId? = null,
) : CouchdbDatabaseListQueryDTO
