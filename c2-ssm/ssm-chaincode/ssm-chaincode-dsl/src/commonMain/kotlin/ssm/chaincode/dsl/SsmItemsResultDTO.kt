package ssm.chaincode.dsl

import f2.dsl.cqrs.Event
import kotlin.js.JsExport
import kotlin.js.JsName

@JsExport
@JsName("SsmItemsResultDTO")
interface SsmItemsResultDTO<T> : Event {
    val items: Array<T>
}
