package ssm.sdk.core

import io.komune.c2.chaincode.dsl.ChaincodeUri
import ssm.chaincode.dsl.model.SessionName

data class GetSessionQuery(val chaincodeUri: ChaincodeUri, val sessionName: SessionName)
