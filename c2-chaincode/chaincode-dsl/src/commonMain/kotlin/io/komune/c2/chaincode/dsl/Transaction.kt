package io.komune.c2.chaincode.dsl

import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable

/**
 * @d2 model
 * @parent [ssm.chaincode.dsl.SsmChaincodeD2Model]
 * @title SSM-CHAINCODE/Blockchain Content
 */
// Flat as on the wire, one parameter per TransactionDTO field; a data class would add copy and componentN to the
// exported JS surface, and compare `nonce` by reference.
@Suppress("LongParameterList", "UseDataClass")
@Serializable
@JsName("Transaction")
@JsExport
class Transaction(
    override val transactionId: TransactionId,
    override val blockId: BlockId,
    override val timestamp: Long,
    override val isValid: Boolean,
    override val channelId: String,
    override val creator: IdentitiesInfo,
    override val nonce: ByteArray,
) : TransactionDTO
