package ssm.chaincode.dsl.query

import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable
import ssm.chaincode.dsl.SsmItemResultDTO
import ssm.chaincode.dsl.model.SsmSessionState

/**
 * @d2 event
 * @parent [SsmGetSessionQueryFunction]
 * @title Get Session: Result
 */
@Serializable
@JsExport
@JsName("SsmGetSessionResult")
class SsmGetSessionResult(
    /**
     * The current state of the session if it exists.
     */
    override val item: SsmSessionState?,
) : SsmItemResultDTO<SsmSessionState>
