package ssm.sync.sdk

import ssm.chaincode.dsl.model.SessionName
import ssm.chaincode.dsl.model.uri.SsmUri
import ssm.data.dsl.model.DataSsmSessionState

data class SsmSessionSyncResult(
    val ssm: SsmUri,
    val name: SessionName,
    val logs: List<DataSsmSessionState>
)
