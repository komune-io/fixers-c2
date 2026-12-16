package ssm.data.dsl.model

import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable
import ssm.chaincode.dsl.model.Ssm
import ssm.chaincode.dsl.model.uri.SsmUri
import ssm.chaincode.dsl.model.uri.SsmVersion

/**
 * @d2 model
 * @parent [ssm.data.dsl.DataSsmD2Model]
 * Represents an [SSM][Ssm] with metadata
 * title DataSSM
 */
@Serializable
@JsExport
@JsName("DataSsm")
// @JsExport: a data class would add copy and componentN to the JS surface.
@Suppress("UseDataClass")
class DataSsm(
    override val uri: SsmUri,
    override val ssm: Ssm,
    override val channel: DataChannel,
    override val version: SsmVersion?,
) : DataSsmDTO
