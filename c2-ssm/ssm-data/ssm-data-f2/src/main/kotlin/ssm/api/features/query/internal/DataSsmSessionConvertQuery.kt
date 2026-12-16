package ssm.api.features.query.internal

import ssm.chaincode.dsl.model.SsmSessionState
import ssm.chaincode.dsl.model.uri.SsmUri

data class DataSsmSessionConvertQuery(
    val ssmUri: SsmUri,
    val sessionState: SsmSessionState
)
