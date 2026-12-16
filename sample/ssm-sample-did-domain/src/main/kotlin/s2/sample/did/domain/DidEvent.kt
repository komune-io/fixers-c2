package s2.sample.did.domain

import s2.dsl.automate.S2Event

interface DidEvent : S2Event<DidState, DidId>
