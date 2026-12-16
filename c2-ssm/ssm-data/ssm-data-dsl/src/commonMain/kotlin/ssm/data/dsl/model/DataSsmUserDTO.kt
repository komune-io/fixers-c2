package ssm.data.dsl.model

import kotlin.js.JsExport
import kotlin.js.JsName
import ssm.chaincode.dsl.model.Agent
import ssm.chaincode.dsl.model.AgentDTO

@JsExport
@JsName("DataSsmUserDTO")
interface DataSsmUserDTO {
    /**
     * Agent able to interact with an SSM.
     */
    val agent: AgentDTO
}
