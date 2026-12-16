package ssm.chaincode.dsl.model

import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable

typealias SessionName = String

/**
 * The Session State represents a snapshot of a session on a given state machine.
 * It holds the current state index, public and private data relevant to the SSM session.
 * The iteration is incremented at every transition.
 * The originating transition allows to track the session history in the ledger.
 * @d2 model
 * @parent [SsmSession]
 * @order 10
 */
@Serializable
@JsExport
@JsName("SsmSessionState")
data class SsmSessionState(
    override val ssm: SsmName?,
    override val session: SessionName,
    override val roles: Map<String, String>?,
    @Contextual
    override val public: Any?,
    override val private: Map<String, String>? = hashMapOf(),
    override val origin: SsmTransition?,
    override val current: Int,
    override val iteration: Int,
) : SsmSessionStateDTO
