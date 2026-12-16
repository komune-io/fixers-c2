package ssm.couchdb.dsl.query

import f2.dsl.cqrs.page.PageQueryDTO
import kotlin.js.JsExport
import kotlin.js.JsName
import ssm.chaincode.dsl.model.ChaincodeId
import ssm.chaincode.dsl.model.ChannelId

/**
 * @d2 query
 * @parent [CouchdbSsmListQueryFunction]
 * @title Parameters
 */
@JsExport
@JsName("CouchdbSsmListQueryDTO")
interface CouchdbSsmListQueryDTO : PageQueryDTO {
    /**
     * The unique id of a channel.
     */
    val channelId: ChannelId
    /**
     * The unique id of a chaincode.
     */
    val chaincodeId: ChaincodeId
}
