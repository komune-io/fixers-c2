package ssm.tx.dsl.features.user

import io.komune.c2.chaincode.dsl.TransactionId
import ssm.tx.dsl.features.SsmCommandResultDTO

/**
 * @d2 event
 * @parent [SsmTxUserGrantFunction]
 * @title Grant User: Response
 */
class SsmUserGrantedResult(
    override val transactionId: TransactionId,
) : SsmCommandResultDTO
