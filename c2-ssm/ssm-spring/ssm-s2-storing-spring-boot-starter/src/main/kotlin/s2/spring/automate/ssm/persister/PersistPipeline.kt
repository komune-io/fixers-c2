package s2.spring.automate.ssm.persister

import kotlinx.coroutines.flow.Flow
import s2.automate.core.persist.PersistOutcome
import ssm.sdk.dsl.CommandOutcome

/** How one kind of transition is turned into chaincode commands, outcomes and reconcile candidates. */
internal data class PersistPipeline<ITEM, COMMAND, EVENT>(
    val buildCommand: (ITEM) -> COMMAND,
    val msgIdOf: (COMMAND) -> String,
    val send: suspend (Flow<COMMAND>) -> Flow<CommandOutcome>,
    val eventOf: (ITEM) -> EVENT,
    val toCandidate: (ITEM, COMMAND, PersistOutcome<EVENT>) -> ReconcileCandidate<EVENT>,
)
