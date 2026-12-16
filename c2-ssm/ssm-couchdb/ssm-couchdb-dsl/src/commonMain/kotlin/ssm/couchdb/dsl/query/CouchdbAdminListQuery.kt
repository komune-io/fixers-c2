package ssm.couchdb.dsl.query

import f2.dsl.fnc.F2Function
import io.komune.c2.chaincode.dsl.ChaincodeUri
import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable

/**
 * @title Fetch all admins
 * @d2 function
 * @order 20
 * @parent [ssm.couchdb.dsl.CouchdbSsmD2Query]
 */
typealias CouchdbAdminListQueryFunction = F2Function<CouchdbAdminListQueryDTO, CouchdbAdminListQueryResultDTO>

@Serializable
@JsExport
@JsName("CouchdbAdminListQuery")
// @JsExport: a data class would add copy and componentN to the JS surface.
@Suppress("UseDataClass")
class CouchdbAdminListQuery(
    override val chaincodeUri: ChaincodeUri
) : CouchdbAdminListQueryDTO
