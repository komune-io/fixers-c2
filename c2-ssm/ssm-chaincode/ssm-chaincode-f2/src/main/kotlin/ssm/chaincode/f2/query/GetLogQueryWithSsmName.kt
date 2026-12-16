package ssm.chaincode.f2.query

import ssm.chaincode.dsl.model.SsmName
import ssm.sdk.core.GetLogQuery

data class GetLogQueryWithSsmName(
    val ssmName: SsmName,
    val getLogQuery: GetLogQuery,
)
