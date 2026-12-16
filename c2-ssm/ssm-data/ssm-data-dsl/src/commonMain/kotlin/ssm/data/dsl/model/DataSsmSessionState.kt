package ssm.data.dsl.model

import io.komune.c2.chaincode.dsl.Transaction
import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable
import ssm.chaincode.dsl.model.SsmSessionState

/**
 * @d2 model
 * @parent [ssm.data.dsl.DataSsmD2Model]
 * Represents an SSM session state with metadata
 */
@Serializable
@JsExport
@JsName("DataSsmSessionState")
// @JsExport: a data class would add copy and componentN to the JS surface.
@Suppress("UseDataClass")
class DataSsmSessionState(
    override val details: SsmSessionState,
    override val transaction: Transaction?,
) : DataSsmSessionStateDTO
