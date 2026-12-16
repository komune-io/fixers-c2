package ssm.sync.sdk.cucumber

import ssm.couchdb.dsl.model.DocTypeName

data class CucumberChanges(
    val objectId: String,
    val docType: DocTypeName,
)
