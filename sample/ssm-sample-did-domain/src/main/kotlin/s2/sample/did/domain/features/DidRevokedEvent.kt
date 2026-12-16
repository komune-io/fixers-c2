package s2.sample.did.domain.features

import kotlinx.serialization.Serializable
import s2.sample.did.domain.DidEvent
import s2.sample.did.domain.DidId
import s2.sample.did.domain.DidState

@Serializable
data class DidRevokedEvent(
    override val id: DidId,
    override val type: DidState,
) : DidEvent
