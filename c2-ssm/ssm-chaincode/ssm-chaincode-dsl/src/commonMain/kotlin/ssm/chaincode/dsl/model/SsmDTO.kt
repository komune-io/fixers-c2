package ssm.chaincode.dsl.model

import kotlin.js.JsExport
import kotlin.js.JsName

@JsExport
@JsName("SsmDTO")
interface SsmDTO {
    /**
     * The unique identifier of a ssm.
     */
    val name: SsmName

    /**
     * The definition of the State Machine.
     * @example [[
     * 	{
     * 		"from": 0,
     * 		"to": 1,
     * 		"role": "Provider",
     * 		"action": "Build"
     * 	}, {
     * 		"from": 1,
     * 		"to": 2,
     * 		"role": "Seller",
     * 		"action": "Sell"
     * 	}, {
     * 		"from": 2,
     * 	    "to": 3,
     * 	    "role": "Buyer",
     * 	    "action": "Buy"
     * 	}
     * ]]
     */
    val transitions: List<SsmTransitionDTO>
}
