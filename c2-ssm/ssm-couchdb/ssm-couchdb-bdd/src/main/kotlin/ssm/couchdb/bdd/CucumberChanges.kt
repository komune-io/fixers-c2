package ssm.couchdb.bdd

import ssm.couchdb.dsl.model.DocTypeName

data class CucumberChanges(
    val objectId: String,
    val docType: DocTypeName,
)
