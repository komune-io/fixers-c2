package ssm.sdk.core

import io.komune.c2.chaincode.dsl.Block
import io.komune.c2.chaincode.dsl.BlockId
import io.komune.c2.chaincode.dsl.ChaincodeUri
import io.komune.c2.chaincode.dsl.Transaction
import io.komune.c2.chaincode.dsl.TransactionId

interface SsmLedgerQueryService {
    suspend fun listTransactions(chaincodeUri: ChaincodeUri): List<TransactionId>
    suspend fun getTransaction(chaincodeUri: ChaincodeUri, txId: TransactionId): Transaction?
    suspend fun listBlocks(chaincodeUri: ChaincodeUri): List<BlockId>
    suspend fun getBlock(chaincodeUri: ChaincodeUri, blockId: BlockId): Block?
    suspend fun getTransactions(queries: List<GetTransactionQuery>): List<Transaction?>
    suspend fun getBlocks(queries: List<GetBlockQuery>): List<Block>
}
