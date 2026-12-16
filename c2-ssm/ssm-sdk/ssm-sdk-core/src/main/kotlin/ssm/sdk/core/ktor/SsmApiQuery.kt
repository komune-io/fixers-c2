package ssm.sdk.core.ktor

import io.komune.c2.chaincode.dsl.ChaincodeUri
import ssm.sdk.core.invoke.builder.HasGet

data class SsmApiQuery(
    val chaincodeUri: ChaincodeUri,
    val value: String,
    val query: HasGet,
)
