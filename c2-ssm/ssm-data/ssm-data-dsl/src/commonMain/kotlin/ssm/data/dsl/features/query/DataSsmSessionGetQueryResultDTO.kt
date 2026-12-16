package ssm.data.dsl.features.query

import f2.dsl.cqrs.Event
import kotlin.js.JsExport
import kotlin.js.JsName
import ssm.data.dsl.model.DataSsmSessionDTO

@JsExport
@JsName("DataSsmSessionGetQueryResultDTO")
interface DataSsmSessionGetQueryResultDTO: Event {
    /**
     * The retrieved session if it exists.
     */
    val item: DataSsmSessionDTO?
}
