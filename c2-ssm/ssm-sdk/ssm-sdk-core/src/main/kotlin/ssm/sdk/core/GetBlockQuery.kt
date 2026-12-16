package ssm.sdk.core

import io.komune.c2.chaincode.dsl.BlockId
import io.komune.c2.chaincode.dsl.ChaincodeUri

data class GetBlockQuery(val chaincodeUri: ChaincodeUri, val blockId: BlockId)
