package ssm.sdk.core

import io.komune.c2.chaincode.dsl.ChaincodeUri
import io.komune.c2.chaincode.dsl.TransactionId

data class GetTransactionQuery(val chaincodeUri: ChaincodeUri, val txId: TransactionId)
