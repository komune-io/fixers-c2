package ssm.sync.sdk

import ssm.couchdb.dsl.model.ChangeEventId

data class SyncSsmCommandResult(
    override val lastEventId: ChangeEventId?,
    override val items: List<SsmSessionSyncResult>
): SyncSsmCommandResultDTO
