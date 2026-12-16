package s2.sample.did.domain

import kotlinx.serialization.Serializable
import s2.dsl.automate.S2Role

@Serializable
sealed class DidRole : S2Role {
    class Admin : DidRole()
    class Owner : DidRole()

    override fun toString(): String = this::class.simpleName.orEmpty()
}
