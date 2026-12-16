package s2.sample.did.domain

import s2.dsl.automate.builder.s2
import s2.sample.did.domain.features.DidAddPublicKeyCommand
import s2.sample.did.domain.features.DidCreateCommand
import s2.sample.did.domain.features.DidRevokeCommand
import s2.sample.did.domain.features.DidRevokePublicKeyCommand

typealias DidId = String
val didS2 = s2 {
    name = "DidS2"
    init<DidCreateCommand> {
        to = DidState.Created()
        role = DidRole.Admin()
    }
    transaction<DidAddPublicKeyCommand> {
        from = DidState.Created()
        to = DidState.Activated()
        role = DidRole.Owner()
    }
    transaction<DidRevokeCommand> {
        from = DidState.Activated()
        to = DidState.Revoked()
        role = DidRole.Owner()
    }
    transaction<DidRevokePublicKeyCommand> {
        from = DidState.Activated()
        to = DidState.Activated()
        role = DidRole.Owner()
    }
}
