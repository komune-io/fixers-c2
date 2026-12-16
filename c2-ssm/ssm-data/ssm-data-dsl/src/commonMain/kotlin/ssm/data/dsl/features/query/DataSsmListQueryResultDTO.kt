package ssm.data.dsl.features.query

import kotlin.js.JsExport
import kotlin.js.JsName
import ssm.data.dsl.model.DataSsmDTO

@JsExport
@JsName("DataSsmListQueryResultDTO")
interface DataSsmListQueryResultDTO {
    /**
     * List of all retrieved SSMs.
     */
    val items: List<DataSsmDTO>
}
