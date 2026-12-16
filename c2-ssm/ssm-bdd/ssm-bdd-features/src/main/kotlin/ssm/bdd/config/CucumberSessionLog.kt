package ssm.bdd.config

import ssm.chaincode.dsl.model.SsmAction
import ssm.chaincode.dsl.model.SsmRole

data class CucumberSessionLog(
    val current: Int,
    val iteration: Int,
    val originAction: SsmAction?,
    val originFrom: Int?,
    val originTo: Int?,
    val originRole: SsmRole?,
)
