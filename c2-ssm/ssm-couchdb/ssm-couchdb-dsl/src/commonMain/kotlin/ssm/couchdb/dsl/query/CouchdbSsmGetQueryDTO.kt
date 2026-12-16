package ssm.couchdb.dsl.query

import f2.dsl.cqrs.Query
import kotlin.js.JsExport
import kotlin.js.JsName
import ssm.chaincode.dsl.model.ChaincodeId
import ssm.chaincode.dsl.model.ChannelId
import ssm.chaincode.dsl.model.SsmName

/**
 * @d2 query
 * @parent [CouchdbSsmGetQueryFunction]
 * @title Parameters
 */
@JsExport
@JsName("CouchdbSsmGetQueryDTO")
interface CouchdbSsmGetQueryDTO : Query {
    /**
     * The unique id of a channel.
     */
    val channelId: ChannelId
    /**
     * The unique id of a chaincode.
     */
    val chaincodeId: ChaincodeId

    /**
     * The name of ssm.
     * @example "ssmkomune"
     */
    val ssmName: SsmName
}
