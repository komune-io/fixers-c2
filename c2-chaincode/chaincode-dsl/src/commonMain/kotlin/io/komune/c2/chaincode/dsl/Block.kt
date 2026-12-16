package io.komune.c2.chaincode.dsl

import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable

/**
 * Block of transactions stored within the blockchain.
 * @d2 model
 * @parent [ssm.chaincode.dsl.SsmChaincodeD2Model]
 */
// A data class would add copy and componentN to the exported JS surface.
@Suppress("UseDataClass")
@Serializable
@JsExport
@JsName("Block")
class Block(
    override val blockId: BlockId,
    override val previousHash: ByteArray,
    override val dataHash: ByteArray,
    override val transactions: List<Transaction>,
) : BlockDTO
