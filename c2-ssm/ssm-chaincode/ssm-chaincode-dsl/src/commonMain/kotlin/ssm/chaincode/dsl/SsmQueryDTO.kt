package ssm.chaincode.dsl

import f2.dsl.cqrs.Query
import io.komune.c2.chaincode.dsl.ChaincodeUri
import kotlin.js.JsExport
import kotlin.js.JsName

@JsExport
@JsName("SsmQueryDTO")
interface SsmQueryDTO : Query {
    /**
     * Uri of the chaincode.
     * @example "chaincode:sandbox:thessm"
     */
    val chaincodeUri: ChaincodeUri
}
