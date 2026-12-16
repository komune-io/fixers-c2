package ssm.couchdb.dsl.query

import f2.dsl.cqrs.page.PageQueryDTO
import io.komune.c2.chaincode.dsl.ChaincodeUriDTO
import kotlin.js.JsExport
import kotlin.js.JsName
import ssm.chaincode.dsl.model.SsmName

@JsExport
@JsName("CouchdbSsmSessionStateListQueryDTO")
interface CouchdbSsmSessionStateListQueryDTO : PageQueryDTO {
    /**
     * The unique uri of a channel.
     */
    val chaincodeUri: ChaincodeUriDTO
    /**
     * The unique identifier of a ssm.
     */
    val ssm: SsmName?
}
