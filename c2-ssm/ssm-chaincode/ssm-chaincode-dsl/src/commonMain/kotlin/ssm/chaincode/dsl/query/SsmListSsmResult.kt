package ssm.chaincode.dsl.query

import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable
import ssm.chaincode.dsl.SsmItemsResultDTO
import ssm.chaincode.dsl.model.SsmName

/**
 * @d2 event
 * @parent [SsmListSsmQueryFunction]
 * @title List SSMs: Result
 */
@Serializable
@JsExport
@JsName("SsmListSsmResult")
class SsmListSsmResult(
    /**
     * Names of all known SSMs.
     * @example [["ProductLogistic", "Delivery", "Mobility"]]
     */
    override val items: Array<SsmName>,
) : SsmItemsResultDTO<SsmName>
