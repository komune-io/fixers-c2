package ssm.tx.dsl.features.user

import io.komune.c2.chaincode.dsl.TransactionId
import ssm.tx.dsl.features.SsmCommandResultDTO

/**
 * @d2 event
 * @parent [SsmTxUserRegisterFunction]
 * @title Register User: Response
 */
class SsmUserRegisteredResult(
    override val transactionId: TransactionId
) : SsmCommandResultDTO
