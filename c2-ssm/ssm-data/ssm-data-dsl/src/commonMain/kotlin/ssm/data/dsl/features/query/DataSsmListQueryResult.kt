package ssm.data.dsl.features.query

import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable
import ssm.data.dsl.model.DataSsm

/**
 * @d2 event
 * @parent [DataSsmListQueryFunction]
 * @title List SSMs: Result
 */
@Serializable
@JsExport
@JsName("DataSsmListQueryResult")
// @JsExport: a data class would add copy and componentN to the JS surface.
@Suppress("UseDataClass")
class DataSsmListQueryResult(
    override val items: List<DataSsm>,
) : DataSsmListQueryResultDTO
