package ssm.sdk.core

import io.komune.c2.chaincode.dsl.ChaincodeUri
import ssm.chaincode.dsl.model.SsmName

data class GetSsmQuery(val chaincodeUri: ChaincodeUri, val name: SsmName)
