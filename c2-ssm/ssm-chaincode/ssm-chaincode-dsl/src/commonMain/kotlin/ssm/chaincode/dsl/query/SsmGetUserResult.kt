package ssm.chaincode.dsl.query

import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable
import ssm.chaincode.dsl.SsmItemResultDTO
import ssm.chaincode.dsl.model.Agent

/**
 * @d2 event
 * @parent [SsmGetUserFunction]
 * @title Get User: Result
 */
@Serializable
@JsExport
@JsName("SsmGetUserResult")
class SsmGetUserResult(
    /**
     * The user found.
     */
    override val item: Agent?,
) : SsmItemResultDTO<Agent>
