package ssm.chaincode.dsl.query

import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable
import ssm.chaincode.dsl.SsmItemsResultDTO
import ssm.chaincode.dsl.model.AgentName

/**
 * @d2 event
 * @parent [SsmListUserQueryFunction]
 * @title List Users: Result
 */
@Serializable
@JsExport
@JsName("SsmListUserResult")
class SsmListUserResult(
    override val items: Array<AgentName>,
) : SsmItemsResultDTO<AgentName>
