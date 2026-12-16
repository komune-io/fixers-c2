package ssm.chaincode.dsl.model

import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable

typealias SsmAction = String
typealias SsmRole = String

/**
 * @D2 model
 * @parent [ssm.chaincode.dsl.SsmChaincodeD2Model]
 */
@Serializable
@JsExport
@JsName("SsmTransition")
data class SsmTransition(
    override val from: Int,
    override val to: Int,
    override val role: SsmRole,
    override val action: SsmAction,
) : SsmTransitionDTO
