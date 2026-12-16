package ssm.chaincode.dsl.model

import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable

/**
 * The unique identifier of a ssm.
 * @d2 model
 * @parent [ssm.chaincode.dsl.SsmChaincodeD2Model]
 * @example "ProductLogistic"
 */
typealias SsmName = String

/**
 * @title Signing State Machine
 * @parent [ssm.chaincode.dsl.SsmChaincodeD2Model]
 * @D2 model
 * In a blockchain, smart-contracts are programs designed to implement a transaction between several parties.
 * Smart-contracts are usually written in programming languages such as Solidity for Ethereum,
 * Golang (Go) or Node.js for Hyperledger fabric based blockchains,
 * or almost about any language according to the underlying blockchain implementation. \
 * A Signing State Machine (SSM) is a smart contract written with a more constrained paradigm
 * than plain programming languages, based on a finite state automaton.
 */
@Serializable
@JsExport
@JsName("Ssm")
data class Ssm(
    override val name: SsmName,
    override val transitions: List<SsmTransition>,
) : SsmDTO
