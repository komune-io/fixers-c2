package s2.spring.sourcing.ssm

import s2.dsl.automate.S2Automate
import ssm.chaincode.dsl.model.SessionName
import ssm.chaincode.dsl.model.SsmContext
import ssm.chaincode.dsl.model.SsmSession
import ssm.sdk.core.command.SsmPerformCommand
import ssm.sdk.core.command.SsmStartCommand
import java.util.UUID

/** Builds the chaincode commands an [EventPersisterSsm] sends for each event. */
internal class SsmEventCommands<EVENT : Any>(
    private val s2Automate: S2Automate,
    private val target: SsmSourcingTarget,
    private val format: SsmEventFormat<EVENT>,
) {

    fun start(event: EVENT, sessionName: SessionName) = SsmStartCommand(
        msgId = UUID.randomUUID().toString(),
        session = SsmSession(
            ssm = s2Automate.name,
            session = sessionName,
            roles = mapOf(target.agentSigner.name to s2Automate.transitions.first().role.name),
            public = format.encode(event),
            private = emptyMap(),
        ),
        signerName = target.agentSigner.name,
        chaincodeUri = target.chaincodeUri,
    )

    fun perform(event: EVENT, sessionName: SessionName, iteration: Int) = SsmPerformCommand(
        msgId = UUID.randomUUID().toString(),
        action = requireNotNull(event::class.simpleName) { "An anonymous class cannot name an SSM action" },
        context = SsmContext(
            session = sessionName,
            public = format.encode(event),
            private = emptyMap(),
            iteration = iteration,
        ),
        signerName = target.agentSigner.name,
        chaincodeUri = target.chaincodeUri,
    )
}
