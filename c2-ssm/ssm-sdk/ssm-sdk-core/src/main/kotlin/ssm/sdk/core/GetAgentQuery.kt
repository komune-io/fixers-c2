package ssm.sdk.core

import io.komune.c2.chaincode.dsl.ChaincodeUri
import ssm.chaincode.dsl.model.AgentName

data class GetAgentQuery(val chaincodeUri: ChaincodeUri, val agentName: AgentName)
