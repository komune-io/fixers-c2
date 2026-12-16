package ssm.chaincode.dsl.query

import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable
import ssm.chaincode.dsl.SsmItemsResultDTO
import ssm.chaincode.dsl.model.SessionName

/**
 * @d2 event
 * @parent [SsmListSessionQueryFunction]
 * @title List Sessions: Result
 */
@Serializable
@JsExport
@JsName("SsmListSessionResult")
class SsmListSessionResult(
    /**
     * Names of all sessions.
     * @example [["49b6566c-5616-4ca2-a94d-e3038a05f28e", "7f3af888-cb6f-4cc4-9471-8b75cf771e2e"]]
     */
    override val items: Array<SessionName>,
) : SsmItemsResultDTO<SessionName>
