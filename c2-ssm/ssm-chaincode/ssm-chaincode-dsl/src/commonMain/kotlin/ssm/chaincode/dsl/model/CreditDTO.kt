package ssm.chaincode.dsl.model

import kotlin.js.JsExport
import kotlin.js.JsName

@JsExport
@JsName("CreditDTO")
interface CreditDTO {
    val amount: Int
}
