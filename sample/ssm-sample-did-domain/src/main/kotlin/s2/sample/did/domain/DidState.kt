package s2.sample.did.domain

import kotlinx.serialization.Serializable
import s2.dsl.automate.S2State

@Serializable
open class DidState(
    override val position: Int,
) : S2State {
    @Serializable
    class Created : DidState(0)

    @Serializable
    class Activated : DidState(1)

    @Serializable
    class Revoked : DidState(2)
}
