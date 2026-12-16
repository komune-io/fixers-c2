package ssm.chaincode.dsl.model

import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable

/**
 * Describes a session context for a given iteration.
 * @d2 model
 * @parent [SsmSession]
 */
@Serializable
@JsExport
@JsName("SsmContext")
data class SsmContext(
    override val session: String,
    override val public: String,
    override val iteration: Int,
    override val private: Map<String, String>? = null,
) : SsmContextDTO
