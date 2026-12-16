package ssm.couchdb.dsl.query

import f2.dsl.cqrs.Query
import kotlin.js.JsExport
import kotlin.js.JsName
import ssm.chaincode.dsl.model.ChaincodeId
import ssm.chaincode.dsl.model.ChannelId
import ssm.chaincode.dsl.model.SessionName
import ssm.chaincode.dsl.model.SsmName
import ssm.couchdb.dsl.model.ChangeEventId

/**
 * @title Get Database: Parameters
 * @d2 model
 * @parent [CouchdbDatabaseGetQueryFunction]
 */
@JsExport
@JsName("CouchdbDatabaseGetChangesQueryDTO")
interface CouchdbDatabaseGetChangesQueryDTO : Query {
    /**
     * The unique id of a channel.
     */
    val channelId: ChannelId
    /**
     * The unique id of a chaincode.
     */
    val chaincodeId: ChaincodeId
    /**
     * The name of a ssm.
     */
    val ssmName: SsmName
    /**
     * The name of a session.
     */
    val sessionName: SessionName?
    /**
     * Filter to start the results from the the ID of the last events received by the server on a previous connection.
     */
    val lastEventId: ChangeEventId?
    /**
     * Filter to start the results from the the ID of the last events received by the server on a previous connection.
     */
    val limit: Long?
}
