package ssm.data.dsl.features.query

import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable
import ssm.data.dsl.model.DataSsmSessionState

/**
 * @d2 event
 * @parent [DataSsmSessionLogListQueryFunction]
 * @title List Session Logs: Result
 */
@Serializable
@JsExport
@JsName("SsmSessionLogListQueryResult")
// @JsExport: a data class would add copy and componentN to the JS surface.
@Suppress("UseDataClass")
class DataSsmSessionLogListQueryResult(
    override val items: List<DataSsmSessionState>,
) : DataSsmSessionLogListQueryResultDTO
