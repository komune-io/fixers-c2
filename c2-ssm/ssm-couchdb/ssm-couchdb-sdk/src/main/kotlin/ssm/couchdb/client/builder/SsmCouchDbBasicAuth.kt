package ssm.couchdb.client.builder

data class SsmCouchDbBasicAuth(
    val username: String,
    val password: String,
) : SsmCouchDbAuth
