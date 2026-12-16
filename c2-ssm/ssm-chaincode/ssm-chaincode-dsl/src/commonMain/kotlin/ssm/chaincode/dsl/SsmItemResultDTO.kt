package ssm.chaincode.dsl

import f2.dsl.cqrs.Event
import kotlin.js.JsExport
import kotlin.js.JsName

@JsExport
@JsName("SsmItemResultDTO")
interface SsmItemResultDTO<T> : Event {
    val item: T?
}
