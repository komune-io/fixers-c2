package ssm.data.dsl.model

import kotlin.js.JsExport
import kotlin.js.JsName
import ssm.chaincode.dsl.model.SsmDTO
import ssm.chaincode.dsl.model.uri.SsmUriDTO
import ssm.chaincode.dsl.model.uri.SsmVersion

@JsExport
@JsName("DataSsmDTO")
interface DataSsmDTO {
    val uri: SsmUriDTO
    /**
     * Description of a state machine.
     */
    val ssm: SsmDTO

    /**
     * Channel in which the SSM has been instantiated.
     */
    val channel: DataChannelDTO

    /**
     * Version of the SSM.
     * @example "1.0"
     */
    val version: SsmVersion?
}
