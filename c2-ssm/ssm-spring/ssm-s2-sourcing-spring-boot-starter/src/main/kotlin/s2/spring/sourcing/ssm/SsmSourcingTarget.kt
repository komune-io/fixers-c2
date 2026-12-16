package s2.spring.sourcing.ssm

import ssm.chaincode.dsl.model.Agent
import ssm.chaincode.dsl.model.uri.ChaincodeUri

/** The chaincode an [EventPersisterSsm] writes to and the agent that signs its commands. */
data class SsmSourcingTarget(
    val chaincodeUri: ChaincodeUri,
    val agentSigner: Agent,
)
