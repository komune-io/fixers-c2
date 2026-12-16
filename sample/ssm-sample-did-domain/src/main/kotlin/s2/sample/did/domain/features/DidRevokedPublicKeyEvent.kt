package s2.sample.did.domain.features

import kotlinx.serialization.Serializable
import s2.sample.did.domain.DidEvent
import s2.sample.did.domain.DidId
import s2.sample.did.domain.DidState

@Serializable
data class DidRevokedPublicKeyEvent(
    override val type: DidState,
    override val id: DidId,
) : DidEvent
