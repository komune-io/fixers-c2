package ssm.chaincode.dsl.config

import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * The configuration needed for reaching the SSM chaincode.
 * @d2 model
 * @parent [ssm.chaincode.dsl.SsmChaincodeD2Model]
 */
@JsExport
@JsName("SsmChaincodePropertiesDTO")
interface SsmChaincodePropertiesDTO {
    /**
     * URL of the peer hosting the chaincode.
     * @example "http://peer.sandbox.Komune.io:9000"
     */
    val url: String
}
