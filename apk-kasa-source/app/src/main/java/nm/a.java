package nm;

import com.tplinkra.iot.events.EventConstants;
import com.tplinkra.smartactions.model.Action;
import com.tplinkra.smartactions.model.Rule;
import com.tplinkra.smartactions.model.RuleAction;
import com.tplinkra.smartactions.model.RuleCondition;
import com.tplinkra.smartactions.model.behavior.ConcurrentExecutionBehavior;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: AutoOffTimerRuleSchema.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000e"}, d2 = {"Lnm/a;", "Lmm/a;", "", "executionTargetId", "", "autoOffTime", "Lcom/tplinkra/smartactions/model/RuleAction;", "c", "Lcom/tplinkra/smartactions/model/Rule;", "a", "Llm/a;", "ruleBuilder", "<init>", "(Llm/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a extends mm.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(lm.a ruleBuilder) {
        super(ruleBuilder);
        j.h(ruleBuilder, "ruleBuilder");
    }

    private final RuleAction c(String executionTargetId, long autoOffTime) {
        Action actionK = lm.a.k(executionTargetId, Long.valueOf(autoOffTime));
        j.g(actionK, "createAutoOffAction(exec…ionTargetId, autoOffTime)");
        RuleAction ruleActionQ = lm.a.q(actionK);
        j.g(ruleActionQ, "createRuleAction(action)");
        return ruleActionQ;
    }

    @Override // mm.b
    public Rule a() {
        RuleCondition ruleConditionT = lm.a.t(getRuleBuilder().v(), q.d(EventConstants.Device.NAME_ON), null);
        String strX = getRuleBuilder().x();
        j.g(strX, "ruleBuilder.executionTargetId");
        Long lW = getRuleBuilder().w();
        j.g(lW, "ruleBuilder.executionDelay");
        Rule ruleBuild = getRuleBuilder().m().condition(ruleConditionT).action(c(strX, lW.longValue())).behavior(lm.a.s(ConcurrentExecutionBehavior.RESTART)).build();
        j.g(ruleBuild, "ruleBuilder.createBaseRu…\n                .build()");
        return ruleBuild;
    }
}
