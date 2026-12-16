package ssm.couchdb.dsl.query

import f2.dsl.cqrs.Query
import kotlin.js.JsExport
import kotlin.js.JsName
import ssm.chaincode.dsl.model.ChaincodeId
import ssm.chaincode.dsl.model.ChannelId
import ssm.couchdb.dsl.model.Database

/**
 * @title Get Database: Parameters
 * @d2 model
 * @parent [CouchdbDatabaseGetQueryFunction]
 */
@JsExport
@JsName("CouchdbDatabaseGetQueryDTO")
interface CouchdbDatabaseGetQueryDTO : Query {
    /**
     * The unique id of a channel.
     */
    val channelId: ChannelId

    /**
     * The unique id of a chaincode.
     */
    val chaincodeId: ChaincodeId
}
