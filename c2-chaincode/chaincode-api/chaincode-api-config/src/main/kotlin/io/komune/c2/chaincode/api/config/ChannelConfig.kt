package io.komune.c2.chaincode.api.config

import io.komune.c2.chaincode.dsl.ChaincodeId
import io.komune.c2.chaincode.dsl.ChannelId
import io.komune.c2.chaincode.dsl.Endorser

data class ChannelConfig(
    val channelId: ChannelId,
    val chaincodeId: List<ChaincodeId>,
    val user: C2ChaincodeConfiguration.UserConfig,
    val config: C2ChaincodeConfiguration.FileConfig,
    val endorsers: List<Endorser>
) {
    companion object
}

fun ChannelConfig.Companion.fromConfig(
    lines: Array<String>,
    user: C2ChaincodeConfiguration.UserConfig,
    config: C2ChaincodeConfiguration.FileConfig,
    endorsers: List<Endorser>
): Map<ChannelId, ChannelConfig> {
    return lines.map { line ->
        ChannelChaincodePair.fromConfig(line)
    }.groupBy(
        keySelector = { it.channelId },
        valueTransform = { it.chainCodeId }
    ).mapValues { (channelId, chaincodeIds) ->
        ChannelConfig(
            channelId = channelId,
            chaincodeId = chaincodeIds,
            user = user,
            config = config,
            endorsers = endorsers
        )

    }
}
