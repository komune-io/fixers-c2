package s2.sample.did.app.config

import org.springframework.stereotype.Service
import s2.sample.did.app.entity.DidEntity
import s2.sample.did.domain.DidId
import s2.sample.did.domain.DidState
import s2.spring.automate.executor.S2AutomateExecutorSpring

@Service
class DidS2Aggregate : S2AutomateExecutorSpring<DidState, DidId, DidEntity>()
