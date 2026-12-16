package ssm.tx.dsl.features.ssm

import io.komune.c2.chaincode.dsl.TransactionId
import ssm.tx.dsl.features.SsmCommandResultDTO

/**
 * @d2 event
 * @parent [SsmTxCreateFunction]
 * @title Create SSM: Response
 */
class SsmCreateResult(
    override val transactionId: TransactionId
) : SsmCommandResultDTO
