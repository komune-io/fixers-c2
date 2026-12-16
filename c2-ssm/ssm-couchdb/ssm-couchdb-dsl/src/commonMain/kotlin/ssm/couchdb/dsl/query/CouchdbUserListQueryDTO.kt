package ssm.couchdb.dsl.query

import f2.dsl.cqrs.Query
import io.komune.c2.chaincode.dsl.ChaincodeUriDTO
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * @title Get all chaincode: Parameters
 * @d2 model
 * @parent [CouchdbUserListQueryFunction]
 */

@JsExport
@JsName("CouchdbUserListQueryDTO")
interface CouchdbUserListQueryDTO : Query {
    /**
     * The unique id of a chaincode.
     */
    val chaincodeUri: ChaincodeUriDTO
}
