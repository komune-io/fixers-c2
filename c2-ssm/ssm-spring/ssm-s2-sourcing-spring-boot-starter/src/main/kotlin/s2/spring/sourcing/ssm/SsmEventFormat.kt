package s2.spring.sourcing.ssm

import kotlin.reflect.KClass
import kotlinx.serialization.json.Json

/** How an [EventPersisterSsm] encodes its events into a session's public state and back. */
data class SsmEventFormat<EVENT : Any>(
    val eventType: KClass<EVENT>,
    val json: Json,
)
