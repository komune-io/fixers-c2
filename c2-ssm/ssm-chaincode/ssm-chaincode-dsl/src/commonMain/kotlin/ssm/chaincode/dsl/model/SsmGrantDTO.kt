package ssm.chaincode.dsl.model

import kotlin.js.JsExport
import kotlin.js.JsName

@JsExport
@JsName("SsmGrantDTO")
interface SsmGrantDTO {
    val user: String
    val iteration: Int
    val credits: Map<String, CreditDTO>
}
