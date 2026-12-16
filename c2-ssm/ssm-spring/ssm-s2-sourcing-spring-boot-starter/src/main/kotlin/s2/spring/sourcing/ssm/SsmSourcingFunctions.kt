package s2.spring.sourcing.ssm

import ssm.chaincode.dsl.query.SsmGetSessionLogsQueryFunction
import ssm.chaincode.f2.features.command.SsmTxSessionPerformActionFunction
import ssm.chaincode.f2.features.command.SsmTxSessionStartFunction
import ssm.data.dsl.features.query.DataSsmSessionGetQueryFunction
import ssm.data.dsl.features.query.DataSsmSessionListQueryFunction

/** The chaincode and data functions an [EventPersisterSsm] writes and reads event sessions through. */
data class SsmSourcingFunctions(
    val ssmSessionStartFunction: SsmTxSessionStartFunction,
    val ssmSessionPerformActionFunction: SsmTxSessionPerformActionFunction,
    val dataSsmSessionGetQueryFunction: DataSsmSessionGetQueryFunction,
    val ssmGetSessionLogsQueryFunction: SsmGetSessionLogsQueryFunction,
    val dataSsmSessionListQueryFunction: DataSsmSessionListQueryFunction,
)
