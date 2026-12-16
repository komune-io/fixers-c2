package s2.spring.automate.ssm.persister

import s2.automate.core.context.AutomateContext
import s2.automate.core.persist.PersistOutcome
import s2.dsl.automate.S2Automate
import ssm.chaincode.dsl.model.SessionName

/** A persisted command paired with the on-chain state it intended to write, for [SsmReconciler]. */
internal class ReconcileCandidate<EVENT>(
    val sessionName: SessionName,
    val targetIteration: Int,
    val intendedPublic: String,
    val event: EVENT,
    val automateContext: AutomateContext<S2Automate>,
    val base: PersistOutcome<EVENT>,
) {
    val msgId: String get() = base.msgId
}
