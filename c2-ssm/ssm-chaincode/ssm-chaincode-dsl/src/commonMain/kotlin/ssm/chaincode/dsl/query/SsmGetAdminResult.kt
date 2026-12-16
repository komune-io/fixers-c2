package ssm.chaincode.dsl.query

import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable
import ssm.chaincode.dsl.SsmItemResultDTO
import ssm.chaincode.dsl.model.Agent

/**
 * @d2 event
 * @parent [SsmGetAdminFunction]
 * @title Get Admin: Result
 */
@JsExport
@Serializable
@JsName("SsmGetAdminResult")
class SsmGetAdminResult(
    /**
     * The admin found.
     */
    override val item: Agent?,
) : SsmItemResultDTO<Agent>
