package ssm.sync.sdk

import ssm.couchdb.dsl.model.ChangeEventId

interface SyncSsmCommandResultDTO {
    val lastEventId: ChangeEventId?
    val items: List<SsmSessionSyncResult>
}
