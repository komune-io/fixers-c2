package io.komune.c2.chaincode.dsl

import kotlin.js.JsExport
import kotlin.js.JsName

@JsExport
@JsName("ChaincodeUriDTO")
interface ChaincodeUriDTO {
    val uri: String
}

fun ChaincodeUriDTO.burst() = ChaincodeUri(uri)

fun ChaincodeUri.Companion.from(channelId: ChannelId, chaincodeId: ChaincodeId): ChaincodeUri =
    ChaincodeUri("chaincode:$channelId:$chaincodeId")
