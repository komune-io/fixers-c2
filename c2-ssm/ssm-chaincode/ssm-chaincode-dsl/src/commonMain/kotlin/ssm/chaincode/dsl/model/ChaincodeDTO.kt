package ssm.chaincode.dsl.model

import kotlin.js.JsExport
import kotlin.js.JsName

@JsExport
@JsName("ChaincodeDTO")
interface ChaincodeDTO {
    val id: ChaincodeId
    val channelId: ChannelId
}
