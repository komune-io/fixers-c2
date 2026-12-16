package s2.sample.did.domain.features

import kotlinx.serialization.Serializable
import s2.sample.did.domain.DidCommand
import s2.sample.did.domain.DidId

@Serializable
data class DidRevokeCommand(
    override val id: DidId,
) : DidCommand
