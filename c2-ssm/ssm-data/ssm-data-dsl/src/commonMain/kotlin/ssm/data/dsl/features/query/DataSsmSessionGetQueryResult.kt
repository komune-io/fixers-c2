package ssm.data.dsl.features.query

import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable
import ssm.data.dsl.model.DataSsmSession

/**
 * @d2 event
 * @parent [DataSsmSessionGetQueryFunction]
 * @title Get Session: Result
 */
@Serializable
@JsExport
@JsName("DataSsmSessionGetQueryResult")
// @JsExport: a data class would add copy and componentN to the JS surface.
@Suppress("UseDataClass")
class DataSsmSessionGetQueryResult(
    override val item: DataSsmSession?,
) : DataSsmSessionGetQueryResultDTO
