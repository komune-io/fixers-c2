package ssm.chaincode.dsl.config

import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable

// A data class would add copy and componentN to the exported JS surface.
@Suppress("UseDataClass")
@Serializable
@JsExport
@JsName("ChaincodeSsmConfig")
class SsmChaincodeProperties(
    override val url: String,
) : SsmChaincodePropertiesDTO
