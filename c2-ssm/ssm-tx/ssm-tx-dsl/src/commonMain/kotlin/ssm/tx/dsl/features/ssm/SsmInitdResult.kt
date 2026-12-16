package ssm.tx.dsl.features.ssm

import f2.dsl.cqrs.Event
import io.komune.c2.chaincode.dsl.TransactionId

/**
 * @d2 event
 * @parent [SsmTxInitFunction]
 * @title Initialize SSM: Response
 */
class SsmInitdResult(
    val results: List<TransactionId>
) : Event
