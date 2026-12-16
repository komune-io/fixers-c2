package ssm.chaincode.dsl.query

import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable
import ssm.chaincode.dsl.SsmItemsResultDTO
import ssm.chaincode.dsl.model.AgentName

/**
 * @d2 event
 * @parent [SsmListAdminQueryFunction]
 * @title List Admins: Result
 */
@Serializable
@JsExport
@JsName("SsmListAdminResult")
class SsmListAdminResult(
    override val items: Array<AgentName>,
) : SsmItemsResultDTO<AgentName>
