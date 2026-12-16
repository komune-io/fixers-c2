package ssm.sync.sdk

import io.komune.c2.chaincode.dsl.ChaincodeUri
import ssm.chaincode.dsl.model.SessionName
import ssm.chaincode.dsl.model.SsmName
import ssm.couchdb.dsl.model.ChangeEventId

interface SyncSsmCommandDTO {
    val lastEventId: ChangeEventId?
    val limit: Long?
    val chaincodeUri: ChaincodeUri
    val ssmName: SsmName?
    val sessionName: SessionName?
}
