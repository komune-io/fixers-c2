package io.komune.c2.chaincode.api.config

import io.komune.c2.chaincode.dsl.ChannelId

class ChannelConfigNotFoundException(channelId: ChannelId) : Exception(channelId)
