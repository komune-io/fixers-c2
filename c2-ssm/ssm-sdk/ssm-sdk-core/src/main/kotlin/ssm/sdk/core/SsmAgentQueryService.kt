package ssm.sdk.core

import io.komune.c2.chaincode.dsl.ChaincodeUri
import ssm.chaincode.dsl.model.Agent
import ssm.chaincode.dsl.model.AgentName

interface SsmAgentQueryService {
    suspend fun listAdmins(chaincodeUri: ChaincodeUri): List<AgentName>
    suspend fun getAdmin(chaincodeUri: ChaincodeUri, username: AgentName): Agent?
    suspend fun listUsers(chaincodeUri: ChaincodeUri): List<AgentName>
    suspend fun getAgent(chaincodeUri: ChaincodeUri, agentName: AgentName): Agent?
    suspend fun getAdmins(queries: List<GetAdminQuery>): List<Agent>
    suspend fun getAgents(queries: List<GetAgentQuery>): List<Agent>
}
