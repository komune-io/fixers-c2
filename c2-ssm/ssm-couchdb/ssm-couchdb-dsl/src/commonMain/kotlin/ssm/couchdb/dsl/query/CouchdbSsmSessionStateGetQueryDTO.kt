package ssm.couchdb.dsl.query

import f2.dsl.cqrs.Query
import io.komune.c2.chaincode.dsl.ChaincodeUriDTO
import kotlin.js.JsExport
import kotlin.js.JsName
import ssm.chaincode.dsl.model.SessionName
import ssm.chaincode.dsl.model.SsmName

@JsExport
@JsName("CouchdbSsmSessionStateGetQueryDTO")
interface CouchdbSsmSessionStateGetQueryDTO : Query {
    val chaincodeUri: ChaincodeUriDTO
    val ssmName: SsmName?
    val sessionName: SessionName
}
