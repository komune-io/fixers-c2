package ssm.data.dsl.features.query

import kotlin.js.JsExport
import kotlin.js.JsName
import ssm.data.dsl.model.DataSsmSessionStateDTO

@JsExport
@JsName("DataSsmSessionLogGetQueryResultDTO")
interface DataSsmSessionLogGetQueryResultDTO {
    /**
     * The retrieved session state and transaction.
     */
    val item: DataSsmSessionStateDTO?
}
