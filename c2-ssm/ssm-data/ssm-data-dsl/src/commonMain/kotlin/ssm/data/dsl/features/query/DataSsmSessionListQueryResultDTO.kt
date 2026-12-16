package ssm.data.dsl.features.query

import kotlin.js.JsExport
import kotlin.js.JsName
import ssm.data.dsl.model.DataSsmSessionDTO

@JsExport
@JsName("DataSsmSessionListQueryResultDTO")
interface DataSsmSessionListQueryResultDTO {
    /**
     * List of all the retrieved sessions.
     */
    val items: List<DataSsmSessionDTO>
}
