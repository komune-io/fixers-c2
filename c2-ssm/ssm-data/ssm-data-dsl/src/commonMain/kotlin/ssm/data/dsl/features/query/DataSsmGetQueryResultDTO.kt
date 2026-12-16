package ssm.data.dsl.features.query

import kotlin.js.JsExport
import kotlin.js.JsName
import ssm.data.dsl.model.DataSsm

@JsExport
@JsName("DataSsmGetQueryResultDTO")
interface DataSsmGetQueryResultDTO {
    /**
     * The retrieved SSM if it exists.
     */
    val item: DataSsm?
}
