package ssm.chaincode.dsl.model

import kotlin.js.JsExport
import kotlin.js.JsName

@JsExport
@JsName("SsmContextDTO")
interface SsmContextDTO : WithPrivate {
    /**
     * Described session.
     * @example [SsmSession.session]
     */
    val session: String

    /**
     * Public data attached to the session for this iteration.
     * @example [SsmSession.public]
     */
    val public: String

    /**
     * Described iteration.
     * @example [SsmSessionState.iteration]
     */
    val iteration: Int

    /**
     * Private data attached to the session.
     * @example [SsmSession.private]
     */
    override val private: Map<String, String>?
}
