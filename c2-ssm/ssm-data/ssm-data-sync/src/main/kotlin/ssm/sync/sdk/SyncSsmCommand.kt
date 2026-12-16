package ssm.sync.sdk

import io.komune.c2.chaincode.dsl.ChaincodeUri
import ssm.chaincode.dsl.model.SessionName
import ssm.chaincode.dsl.model.SsmName
import ssm.couchdb.dsl.model.ChangeEventId

data class SyncSsmCommand(
    override val lastEventId: ChangeEventId?,
    override val chaincodeUri: ChaincodeUri,
    override val ssmName: SsmName,
    override val sessionName: SessionName? = null,
    override val limit: Long? = null,
) : SyncSsmCommandDTO
