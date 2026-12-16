package s2.sample.did.domain.features

import kotlinx.serialization.Serializable
import s2.sample.did.domain.DidId
import s2.sample.did.domain.DidInitCommand

@Serializable
data class DidCreateCommand(
    val id: DidId,
) : DidInitCommand
