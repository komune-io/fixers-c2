package ssm.chaincode.dsl.model

import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable

/**
 * @d2 model
 * @parent [ssm.chaincode.dsl.SsmChaincodeD2Model]
 * @title SSM-CHAINCODE/Session
 * While an [SSM][Ssm] purely describes the structure of a State Machine, a session represents its instantiation.
 * It defines which [agent][Agent] is assigned to which role,
 * and keeps track of every state transition it has undergone.
 */
@Serializable
@JsExport
@JsName("SsmSession")
open class SsmSession(
    override val ssm: SsmName,
    override val session: SessionName,
    override val roles: Map<String, String>,
    override val public: String,
    override val private: Map<String, String>? = hashMapOf(),
) : SsmSessionDTO
