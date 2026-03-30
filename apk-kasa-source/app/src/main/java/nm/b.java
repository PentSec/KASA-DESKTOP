package nm;

import com.tplinkra.iot.events.EventConstants;
import com.tplinkra.smartactions.model.Action;
import com.tplinkra.smartactions.model.Rule;
import com.tplinkra.smartactions.model.RuleAction;
import com.tplinkra.smartactions.model.RuleBehavior;
import com.tplinkra.smartactions.model.RuleCondition;
import com.tplinkra.smartactions.model.behavior.ConcurrentExecutionBehavior;
import com.tplinkra.smartactions.model.execution.Execution;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ControlWithSwitchRuleSchema.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000f"}, d2 = {"Lnm/b;", "Lmm/a;", "", "executionType", "executionTargetId", "Lcom/tplinkra/smartactions/model/RuleAction;", "d", "Lcom/tplinkra/smartactions/model/RuleBehavior;", "c", "Lcom/tplinkra/smartactions/model/Rule;", "a", "Llm/a;", "ruleBuilder", "<init>", "(Llm/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b extends mm.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(lm.a ruleBuilder) {
        super(ruleBuilder);
        j.h(ruleBuilder, "ruleBuilder");
    }

    private final RuleBehavior c() {
        RuleBehavior ruleBehaviorBuild = RuleBehavior.builder().concExecBehavior(ConcurrentExecutionBehavior.RESTART).cooldownPeriodInSecs(1).build();
        j.g(ruleBehaviorBuild, "builder()\n              …\n                .build()");
        return ruleBehaviorBuild;
    }

    private final RuleAction d(String executionType, String executionTargetId) {
        Action actionJ = lm.a.j(Execution.ExecutionBuilder.anExecution().type(executionType).target(executionTargetId).command(com.tplinkra.devicecapability.actions.Action.builder().id("action.smartactions.Mirror").build()).build());
        j.g(actionJ, "createAction(execution)");
        RuleAction ruleActionQ = lm.a.q(actionJ);
        j.g(ruleActionQ, "createRuleAction(action)");
        return ruleActionQ;
    }

    @Override // mm.b
    public Rule a() {
        RuleCondition ruleConditionT = lm.a.t(getRuleBuilder().v(), r.l(EventConstants.Device.NAME_ON, EventConstants.Device.NAME_OFF), null);
        String strY = getRuleBuilder().y();
        j.g(strY, "ruleBuilder.executionType");
        String strX = getRuleBuilder().x();
        j.g(strX, "ruleBuilder.executionTargetId");
        RuleAction ruleActionD = d(strY, strX);
        Rule ruleBuild = getRuleBuilder().m().condition(ruleConditionT).action(ruleActionD).behavior(c()).build();
        j.g(ruleBuild, "ruleBuilder.createBaseRu…\n                .build()");
        return ruleBuild;
    }
}
