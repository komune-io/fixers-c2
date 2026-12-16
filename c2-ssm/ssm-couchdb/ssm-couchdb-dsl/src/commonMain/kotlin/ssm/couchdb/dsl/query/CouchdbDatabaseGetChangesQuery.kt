package ssm.couchdb.dsl.query

import f2.dsl.fnc.F2Function
import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable
import ssm.chaincode.dsl.model.ChaincodeId
import ssm.chaincode.dsl.model.ChannelId
import ssm.chaincode.dsl.model.SessionName
import ssm.chaincode.dsl.model.SsmName
import ssm.couchdb.dsl.model.ChangeEventId

/**
 * @title Retrieves all changes on a database
 * @d2 function
 * @order 20
 * @parent [ssm.couchdb.dsl.CouchdbSsmD2Query]
 */
typealias CouchdbDatabaseGetChangesQueryFunction
        = F2Function<CouchdbDatabaseGetChangesQueryDTO, CouchdbDatabaseGetChangesQueryResultDTO>

@Serializable
@JsExport
@JsName("CouchdbDatabaseGetChangesQuery")
// @JsExport: a data class would add copy and componentN to the JS surface.
@Suppress("UseDataClass")
class CouchdbDatabaseGetChangesQuery(
    override val channelId: ChannelId,
    override val chaincodeId: ChaincodeId,
    override val lastEventId: ChangeEventId?,
    override val ssmName: SsmName,
    override val sessionName: SessionName?,
    override val limit: Long?,
) : CouchdbDatabaseGetChangesQueryDTO
