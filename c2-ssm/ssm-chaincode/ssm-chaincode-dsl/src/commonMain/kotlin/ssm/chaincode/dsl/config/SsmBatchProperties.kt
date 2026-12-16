package ssm.chaincode.dsl.config

import f2.dsl.fnc.operators.BATCH_DEFAULT_CONCURRENCY
import f2.dsl.fnc.operators.BATCH_DEFAULT_SIZE
import f2.dsl.fnc.operators.Batch
import kotlin.js.JsExport
import kotlinx.serialization.Serializable

// A data class would add copy and componentN to the exported JS surface.
@Suppress("UseDataClass")
@JsExport
@Serializable
class SsmBatchProperties(
    override val timeout: Int = 120_000,
    override val size: Int = BATCH_DEFAULT_SIZE,
    override val concurrency: Int = BATCH_DEFAULT_CONCURRENCY
) : BatchPropertiesDTO

/**
 * Converts an instance of [SsmBatchProperties] to a [Batch].
 *
 * @return a new [Batch] instance with the same size and concurrency.
 */
fun SsmBatchProperties.toBatch(): Batch = Batch(size, concurrency)
