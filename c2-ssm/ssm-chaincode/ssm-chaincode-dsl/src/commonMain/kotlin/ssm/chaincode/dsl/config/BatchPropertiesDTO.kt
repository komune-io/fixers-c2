package ssm.chaincode.dsl.config

import kotlin.js.JsExport

/**
 * The configuration needed for a batch.
 * @d2 model
 * @parent [ssm.chaincode.dsl.SsmChaincodeD2Model]
 */
@JsExport
interface BatchPropertiesDTO {
    /**
     * The size of the batch.
     */
    val timeout: Int
    /**
     * The size of the batch.
     */
    val size: Int

    /**
     * The concurrency level of the batch.
     */
    val concurrency: Int
}
