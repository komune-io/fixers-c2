package s2.sample.did.domain.features

import kotlinx.serialization.Serializable
import s2.sample.did.domain.DidEvent
import s2.sample.did.domain.DidState

@Serializable
data class DidCreatedEvent(
    override val id: String,
    override val type: DidState,
) : DidEvent
