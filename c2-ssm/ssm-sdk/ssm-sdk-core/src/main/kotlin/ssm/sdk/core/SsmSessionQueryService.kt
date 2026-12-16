package ssm.sdk.core

import io.komune.c2.chaincode.dsl.ChaincodeUri
import ssm.chaincode.dsl.model.SessionName
import ssm.chaincode.dsl.model.Ssm
import ssm.chaincode.dsl.model.SsmName
import ssm.chaincode.dsl.model.SsmSessionState
import ssm.chaincode.dsl.model.SsmSessionStateLog

interface SsmSessionQueryService {
    suspend fun listSsm(chaincodeUri: ChaincodeUri): List<SsmName>
    suspend fun getSsm(chaincodeUri: ChaincodeUri, name: SsmName): Ssm?
    suspend fun listSession(chaincodeUri: ChaincodeUri): List<SessionName>
    suspend fun getSession(chaincodeUri: ChaincodeUri, sessionName: SessionName): SsmSessionState?
    suspend fun log(chaincodeUri: ChaincodeUri, sessionName: SessionName): List<SsmSessionStateLog>
    suspend fun getSsms(queries: List<GetSsmQuery>): List<Ssm>
    suspend fun getSessions(queries: List<GetSessionQuery>): List<SsmSessionState?>
    suspend fun getLogs(queries: List<GetLogQuery>): List<List<SsmSessionStateLog>>
}
