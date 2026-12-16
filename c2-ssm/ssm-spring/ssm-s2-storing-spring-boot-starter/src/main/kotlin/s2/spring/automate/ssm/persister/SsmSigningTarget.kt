package s2.spring.automate.ssm.persister

import ssm.chaincode.dsl.model.Agent
import ssm.chaincode.dsl.model.uri.ChaincodeUri

/** The chaincode an [SsmAutomatePersister] writes to and the agent that signs its commands. */
data class SsmSigningTarget(
    val chaincodeUri: ChaincodeUri,
    val agentSigner: Agent,
)
