package s2.spring.automate.ssm.persister

import s2.automate.core.context.AutomateContext
import s2.dsl.automate.S2Automate
import ssm.chaincode.dsl.model.SessionName

data class GetAutomateSessionQuery(
    val automateContext: AutomateContext<S2Automate>,
    val sessionId: SessionName
)
