package ssm.data.dsl.features.query

import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable
import ssm.data.dsl.model.DataSsmSessionState

/**
 * @d2 event
 * @parent [DataSsmSessionLogGetQueryFunction]
 * @title Get Session Log: Result
 */
@Serializable
@JsExport
@JsName("DataSsmSessionLogGetQueryResult")
// @JsExport: a data class would add copy and componentN to the JS surface.
@Suppress("UseDataClass")
class DataSsmSessionLogGetQueryResult(
    override val item: DataSsmSessionState?,
) : DataSsmSessionLogGetQueryResultDTO
