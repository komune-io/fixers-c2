package ssm.data.dsl.features.query

import kotlin.js.JsExport
import kotlin.js.JsName
import ssm.data.dsl.model.DataSsmSessionState

@JsExport
@JsName("DataSsmSessionLogListQueryResultDTO")
interface DataSsmSessionLogListQueryResultDTO {
    /**
     * All retrieved logs of the given session.
     */
    val items: List<DataSsmSessionState>
}
