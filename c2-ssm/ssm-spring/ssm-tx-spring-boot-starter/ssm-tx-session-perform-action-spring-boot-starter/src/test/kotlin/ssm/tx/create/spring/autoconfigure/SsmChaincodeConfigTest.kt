package ssm.tx.create.spring.autoconfigure

import ssm.bdd.config.SsmBddConfig

object SsmChaincodeConfigTest {
    val localDockerCompose = SsmBddConfig.Chaincode

    val localDockerComposeParams = mapOf(
        "ssm.chaincode.url" to localDockerCompose.url,
        "ssm.signer.admin.name" to SsmBddConfig.Key.admin.first,
        "ssm.signer.admin.key" to SsmBddConfig.Key.admin.second,
    )
}
