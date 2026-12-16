package ssm.chaincode.dsl.query

import f2.dsl.fnc.F2Function
import io.komune.c2.chaincode.dsl.ChaincodeUri
import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable
import ssm.chaincode.dsl.SsmQueryDTO

/**
 * Retrieves all existing sessions.
 * @d2 function
 * @parent [ssm.chaincode.dsl.SsmChaincodeD2Query]
 * @title List Sessions
 * @order 30
 */
typealias SsmListSessionQueryFunction = F2Function<SsmListSessionQuery, SsmListSessionResult>

/**
 * @d2 query
 * @parent [SsmListSessionQueryFunction]
 * @title List Sessions: Parameters
 */
@Serializable
@JsExport
@JsName("SsmListSessionQuery")
class SsmListSessionQuery(
    override val chaincodeUri: ChaincodeUri,
): SsmQueryDTO
