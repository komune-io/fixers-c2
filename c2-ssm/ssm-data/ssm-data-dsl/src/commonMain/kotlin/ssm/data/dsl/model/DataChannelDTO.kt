package ssm.data.dsl.model

import kotlin.js.JsExport
import kotlin.js.JsName
import ssm.chaincode.dsl.model.ChannelId

@JsExport
@JsName("DataChannelDTO")
interface DataChannelDTO {
    /**
     * Identifier.
     * @example "channel-@komune-io"
     */
    val id: ChannelId
}
