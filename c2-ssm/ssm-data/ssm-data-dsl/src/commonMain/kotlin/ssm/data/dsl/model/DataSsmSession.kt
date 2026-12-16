package ssm.data.dsl.model

import io.komune.c2.chaincode.dsl.Transaction
import io.komune.c2.chaincode.dsl.TransactionDTO
import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable
import ssm.chaincode.dsl.model.SessionName
import ssm.chaincode.dsl.model.uri.SsmUri

/**
 * @d2 model
 * @parent [ssm.data.dsl.DataSsmD2Model]
 * Represents an SSM session with metadata
 */
@Serializable
@JsExport
@JsName("DataSsmSession")
// @JsExport: a data class would add copy and componentN to the JS surface.
@Suppress("UseDataClass")
class DataSsmSession(
    override val sessionName: SessionName,
    override val state: DataSsmSessionState,
    override val channel: DataChannel,
    override val transaction: Transaction?,
    override val ssmUri: SsmUri,
    override val transactions: List<TransactionDTO>,
) : DataSsmSessionDTO
