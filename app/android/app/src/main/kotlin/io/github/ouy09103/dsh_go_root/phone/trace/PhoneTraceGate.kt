package io.github.ouy09103.dsh_go_root.phone.trace

import io.github.ouy09103.dsh_go_root.phone.ConfirmRequest
import io.github.ouy09103.dsh_go_root.phone.Decision
import io.github.ouy09103.dsh_go_root.phone.HandoffCause
import io.github.ouy09103.dsh_go_root.phone.HandoffResult
import io.github.ouy09103.dsh_go_root.phone.HandoffTakeover
import io.github.ouy09103.dsh_go_root.phone.PhoneTasks
import io.github.ouy09103.dsh_go_root.phone.UserGate

/** Observes blocking native gates without changing any approval or handoff behavior. */
class PhoneTraceGate(private val trace: PhoneTrace, private val tasks: PhoneTasks, private val gate: UserGate) : UserGate by gate {
    override fun confirm(request: ConfirmRequest): Decision =
        trace.wait(tasks, "confirm", { it == Decision.DENY || it == Decision.TIMEOUT }) { gate.confirm(request) }

    override fun handoff(reason: String, timeoutMs: Long): HandoffResult =
        trace.wait(tasks, "handoff") { gate.handoff(reason, timeoutMs) }

    override fun handoff(reason: String, timeoutMs: Long, cause: HandoffCause?): HandoffResult =
        trace.wait(tasks, "handoff") { gate.handoff(reason, timeoutMs, cause) }

    override fun handoff(reason: String, timeoutMs: Long, cause: HandoffCause?, owner: PhoneTasks.Owner): HandoffResult =
        trace.wait(tasks, "handoff") { gate.handoff(reason, timeoutMs, cause, owner) }

    override fun handoff(reason: String, timeoutMs: Long, cause: HandoffCause?, owner: PhoneTasks.Owner, takeover: HandoffTakeover?): HandoffResult =
        trace.wait(tasks, "handoff") { gate.handoff(reason, timeoutMs, cause, owner, takeover) }
}
