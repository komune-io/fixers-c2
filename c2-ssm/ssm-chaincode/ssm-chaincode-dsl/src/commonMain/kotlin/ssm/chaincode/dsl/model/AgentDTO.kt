package ssm.chaincode.dsl.model

import kotlin.js.JsExport
import kotlin.js.JsName

@JsExport
@JsName("AgentDTO")
interface AgentDTO {
    /**
     * Identifier of the agent.
     * @example "Adam"
     */
    val name: AgentName

    /**
     * Public key used when signing transactions.
     * @example "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA3MO+2nIRi/cs4WbE+ykzA1ErTfs0QmBIdpZoAsU7YVMKBnBNulxhy2B..."
     */
    val pub: ByteArray
}
