package ssm.chaincode.dsl.model

import kotlin.js.JsExport
import kotlin.js.JsName

@JsExport
@JsName("SsmSessionStateDTO")
interface SsmSessionStateDTO : SsmSessionDTO, WithPrivate {
    override val ssm: SsmName?
    override val session: SessionName
    override val roles: Map<String, String>?
    override val public: Any?
    override val private: Map<String, String>?
    /**
     * Transition that lead to the current state.
     */
    val origin: SsmTransitionDTO?

    /**
     * Current state identifier.
     * @example 2
     */
    val current: Int

    /**
     * Number of iterations the session has undergone before attaining the current state.
     * @example 3
     */
    val iteration: Int
}
