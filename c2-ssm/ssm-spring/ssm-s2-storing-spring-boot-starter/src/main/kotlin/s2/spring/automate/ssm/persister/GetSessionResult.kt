package s2.spring.automate.ssm.persister

import s2.automate.core.context.TransitionAppliedContext
import s2.automate.core.persist.PersistOutcome
import s2.dsl.automate.S2Automate
import s2.dsl.automate.S2State
import s2.dsl.automate.model.WithS2Id
import s2.dsl.automate.model.WithS2State
import ssm.chaincode.dsl.model.SessionName

data class GetSessionResult<STATE, ID : Any, ENTITY, EVENT>(
    val transitionContext: TransitionAppliedContext<STATE, ID, ENTITY, EVENT, S2Automate>,
    val sessionId: SessionName,
    val iteration: Int,
    val failure: PersistOutcome.Rejected<EVENT>? = null,
) where
STATE : S2State,
ENTITY : WithS2State<STATE>,
ENTITY : WithS2Id<ID>
