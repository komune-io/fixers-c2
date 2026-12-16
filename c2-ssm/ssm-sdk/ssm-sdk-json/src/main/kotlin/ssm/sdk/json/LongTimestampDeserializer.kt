package ssm.sdk.json

import java.time.Instant
import tools.jackson.core.JsonParser
import tools.jackson.core.JsonToken
import tools.jackson.databind.DeserializationContext
import tools.jackson.databind.ValueDeserializer

/**
 * Deserializes Long values from ISO date strings or epoch milliseconds.
 * Handles the blockchain API returning timestamps as ISO strings.
 */
internal class LongTimestampDeserializer : ValueDeserializer<Long>() {
    override fun deserialize(p: JsonParser, ctxt: DeserializationContext): Long = when (p.currentToken()) {
        JsonToken.VALUE_NUMBER_INT -> p.longValue
        JsonToken.VALUE_STRING -> p.string.toLongOrNull() ?: Instant.parse(p.string).toEpochMilli()
        else -> throw ctxt.weirdStringException(p.string, Long::class.java, "Expected number or ISO string")
    }
}
