package io.komune.c2.chaincode.api.config

import io.komune.c2.chaincode.dsl.ChaincodeId
import io.komune.c2.chaincode.dsl.ChannelId

data class ChannelChaincodePair(
    val channelId: ChannelId,
    val chainCodeId: ChaincodeId
) {
    companion object {
        fun fromConfig(defaultValue: String): ChannelChaincodePair {
            val ccidByChannel = defaultValue.split("/")
            require(ccidByChannel.size == 2) {
                "Bad ccid argument[${defaultValue}]. Syntax must by channelId/chaincodeId"
            }
            return ChannelChaincodePair(
                channelId = ccidByChannel[0],
                chainCodeId = ccidByChannel[1]
            )
        }
    }
}
