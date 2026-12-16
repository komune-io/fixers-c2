package ssm.chaincode.dsl.model

import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable

@Serializable
@JsExport
@JsName("SsmGrant")
data class SsmGrant(
    val user: String,
    val iteration: Int,
    val credits: Map<String, Credit>,
)
